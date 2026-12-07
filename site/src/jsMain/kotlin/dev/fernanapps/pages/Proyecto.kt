package dev.fernanapps.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextTransform
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.foundation.layout.Spacer
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.rememberPageContext
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.selectors.hover
import com.varabyte.kobweb.silk.style.toAttrs
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.components.common.TechIcon
import dev.fernanapps.components.common.TechIcons
import dev.fernanapps.components.layouts.ArticleNavStyle
import dev.fernanapps.components.layouts.BackLinkStyle
import dev.fernanapps.components.layouts.MarkdownStyle
import dev.fernanapps.content.SiteContent
import dev.fernanapps.data.Project
import dev.fernanapps.routes.Routes
import dev.fernanapps.strings.Strings
import dev.fernanapps.theme.Spacing
import dev.fernanapps.theme.Typography
import dev.fernanapps.toSitePalette
import kotlinx.browser.document
import kotlinx.browser.window
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.await
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div
import org.w3c.dom.Element
import org.w3c.dom.asList

private data class Repo(val owner: String, val name: String)

private fun repoFromUrl(url: String): Repo? {
    val m = Regex("github\\.com/([^/]+)/([^/#?]+)").find(url) ?: return null
    return Repo(m.groupValues[1], m.groupValues[2].removeSuffix(".git"))
}

private suspend fun fetchText(url: String): String {
    val resp = window.fetch(url).await()
    if (!resp.ok) throw RuntimeException("HTTP ${resp.status}")
    return resp.text().await()
}

/**
 * Descarga el README usando solo raw.githubusercontent.com (sin rate limit, a
 * diferencia de la API). Prueba ramas y nombres comunes. Devuelve (markdown, baseUrl).
 */
private suspend fun fetchReadme(repo: Repo): Pair<String, String>? {
    val branches = listOf("main", "master")
    val names = listOf("README.md", "readme.md", "Readme.md")
    for (branch in branches) {
        val base = "https://raw.githubusercontent.com/${repo.owner}/${repo.name}/$branch/"
        for (name in names) {
            try {
                return fetchText(base + name) to base
            } catch (e: Throwable) {
                // probar el siguiente nombre/rama
            }
        }
    }
    return null
}

private fun markdownToHtml(md: String): String {
    val marked = window.asDynamic().marked ?: return md
    return marked.parse(md) as String
}

private const val COPY_ICON_SVG =
    """<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" width="14" height="14"><rect x="9" y="9" width="13" height="13" rx="2" ry="2"></rect><path d="M5 15H4a2 2 0 0 1-2-2V4a2 2 0 0 1 2-2h9a2 2 0 0 1 2 2v1"></path></svg>"""

private const val COLLAPSE_HEIGHT = 340

/** Reescribe imagenes relativas, resalta el codigo y agrega header (lenguaje + copiar) + colapso. */
private fun postProcess(container: Element, baseUrl: String) {
    // Imagenes relativas -> URL raw
    container.querySelectorAll("img").asList().forEach { node ->
        val img = node as Element
        val src = img.getAttribute("src") ?: return@forEach
        if (!src.startsWith("http") && !src.startsWith("//") && !src.startsWith("data:")) {
            img.setAttribute("src", baseUrl + src.trimStart('/'))
        }
    }

    val hljs = window.asDynamic().hljs

    // Cada <pre> -> wrapper con header (lenguaje + copiar) y colapso si es largo.
    container.querySelectorAll("pre").asList().forEach { node ->
        val pre = node as Element
        if (pre.parentElement?.classList?.contains("code-block") == true) return@forEach
        val code = pre.querySelector("code") ?: return@forEach

        val langClass = code.className.split(" ").firstOrNull { it.startsWith("language-") }
        val rawLang = langClass?.removePrefix("language-")?.uppercase()
        val hasLang = rawLang != null && rawLang.isNotBlank() && rawLang != "UNDEFINED"
        val lang = if (hasLang) rawLang else Strings.Article.codeFallback

        // Resaltar SOLO si marked marco un lenguaje (evita auto-deteccion erronea,
        // p.ej. un comando de terminal detectado como CSS)
        if (hljs != null && hasLang) {
            hljs.highlightElement(code)
        }

        val wrapper = document.createElement("div")
        wrapper.className = "code-block"
        pre.parentElement?.insertBefore(wrapper, pre)

        // Header: lenguaje + boton copiar
        val header = document.createElement("div")
        header.className = "code-header"
        val langSpan = document.createElement("span")
        langSpan.className = "code-lang"
        langSpan.textContent = lang
        val copyBtn = document.createElement("button")
        copyBtn.className = "code-copy"
        copyBtn.innerHTML = "$COPY_ICON_SVG<span>${Strings.Article.copyCode}</span>"
        copyBtn.addEventListener("click", {
            window.navigator.clipboard.writeText(code.textContent ?: "")
            val label = copyBtn.querySelector("span")
            copyBtn.classList.add("copied")
            label?.textContent = Strings.Article.copiedCode
            window.setTimeout({
                copyBtn.classList.remove("copied")
                label?.textContent = Strings.Article.copyCode
            }, 2000)
        })
        header.appendChild(langSpan)
        header.appendChild(copyBtn)
        wrapper.appendChild(header)
        wrapper.appendChild(pre)

        // Colapsar si el bloque es largo
        val fullHeight = pre.asDynamic().scrollHeight as Int
        if (fullHeight > COLLAPSE_HEIGHT) {
            wrapper.classList.add("collapsed")
            val moreBtn = document.createElement("button")
            moreBtn.className = "code-more"
            moreBtn.textContent = Strings.Article.showMore
            moreBtn.addEventListener("click", {
                val nowCollapsed = wrapper.classList.toggle("collapsed")
                moreBtn.textContent = if (nowCollapsed) Strings.Article.showMore else Strings.Article.showLess
            })
            wrapper.appendChild(moreBtn)
        }
    }
}

@Composable
private fun ProjectNav() {
    val palette = ColorMode.current.toSitePalette()
    Row(
        ArticleNavStyle.toModifier().backgroundColor(palette.bg.toRgb().copyf(alpha = 0.8f)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Link(Routes.home, variant = UndecoratedLinkVariant.then(UncoloredLinkVariant)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SpanText(
                    SiteContent.profile.logo,
                    Modifier.fontFamily(Typography.mono, "monospace").fontSize(1.5.cssRem)
                        .fontWeight(FontWeight.Medium).color(palette.text)
                )
                SpanText(
                    Strings.logoSlash,
                    Modifier.fontFamily(Typography.mono, "monospace").fontSize(1.5.cssRem).color(palette.accent)
                )
            }
        }
        Spacer()
        Link(
            Routes.projects,
            BackLinkStyle.toModifier(),
            variant = UndecoratedLinkVariant.then(UncoloredLinkVariant)
        ) {
            SpanText("${Strings.Article.backArrow} ${Strings.Project.backToProjects}")
        }
    }
}

@Composable
private fun ProjectHeader(project: Project) {
    val palette = ColorMode.current.toSitePalette()
    Column(
        Modifier.fillMaxWidth().margin(bottom = 48.px).padding(bottom = 32.px)
            .borderBottom(1.px, LineStyle.Solid, palette.border)
    ) {
        Box(
            Modifier.backgroundColor(palette.accent).padding(topBottom = 6.px, leftRight = 12.px)
                .borderRadius(2.px).margin(bottom = 24.px)
        ) {
            SpanText(
                project.badge ?: if (project.caseStudy != null) Strings.Project.caseLabel else Strings.Project.readmeLabel,
                Modifier.fontFamily(Typography.mono, "monospace").fontSize(0.7.cssRem)
                    .color(palette.bg).textTransform(TextTransform.Uppercase).letterSpacing(1.5.px)
            )
        }
        SpanText(
            project.title,
            Modifier.fontFamily(Typography.display, "sans-serif").fontSize(2.8.cssRem)
                .fontWeight(FontWeight.Bold).lineHeight(1.15).letterSpacing((-1).px)
                .color(palette.text).margin(bottom = 20.px)
        )
        SpanText(
            project.description,
            Modifier.fontSize(1.2.cssRem).lineHeight(1.6).color(palette.textSecondary)
        )
    }
}

val SourceCodeButtonStyle = CssStyle {
    base {
        Modifier
            .position(Position.Fixed)
            .bottom(24.px)
            .right(24.px)
            .zIndex(50)
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .gap(8.px)
            .backgroundColor(colorMode.toSitePalette().accent)
            .color(colorMode.toSitePalette().bg)
            .padding(topBottom = 12.px, leftRight = 18.px)
            .borderRadius(4.px)
            .fontFamily(Typography.mono, "monospace")
            .fontSize(0.8.cssRem)
            .fontWeight(FontWeight.Medium)
            .textTransform(TextTransform.Uppercase)
            .letterSpacing(0.5.px)
            .cursor(Cursor.Pointer)
            .boxShadow(0.px, 8.px, 24.px, color = rgba(0, 0, 0, 0.4))
            .transition(Transition.of("transform", 0.2.s), Transition.of("box-shadow", 0.2.s))
    }
    hover {
        Modifier.translateY((-2).px).boxShadow(0.px, 12.px, 28.px, color = colorMode.toSitePalette().accentDim)
    }
}

@Composable
private fun SourceCodeButton(repoUrl: String) {
    Link(repoUrl, variant = UndecoratedLinkVariant.then(UncoloredLinkVariant)) {
        Row(SourceCodeButtonStyle.toModifier(), verticalAlignment = Alignment.CenterVertically) {
            TechIcon(TechIcons.github, size = 16.px)
            SpanText(Strings.Project.sourceCode)
        }
    }
}

@Page
@Composable
fun ProyectoPage() {
    val ctx = rememberPageContext()
    val palette = ColorMode.current.toSitePalette()
    val id = ctx.route.params["id"]
    val repoParam = ctx.route.params["repo"]  // owner/name — atajo para probar cualquier repo
    val project = id?.let { pid -> SiteContent.projects.find { it.id == pid } }
    // Repo desde el proyecto (github) o directo por query param
    val repo = when {
        project?.github != null -> repoFromUrl(project.github)
        repoParam != null -> repoParam.split("/").let { if (it.size == 2) Repo(it[0], it[1]) else null }
        else -> null
    }
    val repoUrl = project?.github ?: repo?.let { "https://github.com/${it.owner}/${it.name}" }

    LaunchedEffect(repo) {
        val docTitle = project?.title ?: repo?.name
        if (docTitle != null) document.title = "$docTitle — ${SiteContent.profile.name}"
    }

    Column(Modifier.fillMaxWidth().minHeight(100.vh).backgroundColor(palette.bg)) {
        ProjectNav()

        Column(
            Modifier.fillMaxWidth().maxWidth(Spacing.articleMaxWidth)
                .align(Alignment.CenterHorizontally)
                .padding(top = 140.px, leftRight = 24.px, bottom = 80.px)
        ) {
            if (project != null) {
                ProjectHeader(project)
            } else if (repo != null) {
                RepoHeader(repo)
            }

            // El contenido se inyecta imperativamente DENTRO del ref del elemento,
            // sin getElementById ni cambios de estado (evita que Compose intente
            // reconciliar un div con DOM externo -> race/crash con READMEs rapidos).
            Div(MarkdownStyle.toModifier().toAttrs {
                ref { el ->
                    el.textContent = Strings.Project.loading
                    val caseStudy = project?.caseStudy
                    val job = MainScope().launch {
                        if (caseStudy != null) renderCaseInto(el, caseStudy) else renderReadmeInto(el, repo)
                    }
                    onDispose { job.cancel() }
                }
            })
        }
    }

    if (repoUrl != null) {
        SourceCodeButton(repoUrl)
    }
}

/** Caso de estudio local (content/cases): mismo render que un README, imagenes relativas al sitio. */
private suspend fun renderCaseInto(el: Element, markdown: String) {
    delay(120)
    el.innerHTML = markdownToHtml(markdown)
    postProcess(el, "/")
}

private suspend fun renderReadmeInto(el: Element, repo: Repo?) {
    if (repo == null) {
        el.textContent = Strings.Project.noRepo
        return
    }
    try {
        val result = fetchReadme(repo)
        if (result == null) {
            el.textContent = Strings.Project.loadError
            return
        }
        val (md, base) = result
        // Dejar que la pagina termine de montarse/pintar antes de inyectar el DOM del
        // README y rasterizar imagenes/codigo. Con READMEs pequenos el fetch resuelve
        // tan rapido que coincide con el primer paint y satura el render.
        delay(120)
        el.innerHTML = markdownToHtml(md)
        postProcess(el, base)
    } catch (e: Throwable) {
        el.textContent = Strings.Project.loadError
    }
}

@Composable
private fun RepoHeader(repo: Repo) {
    val palette = ColorMode.current.toSitePalette()
    Column(
        Modifier.fillMaxWidth().margin(bottom = 48.px).padding(bottom = 32.px)
            .borderBottom(1.px, LineStyle.Solid, palette.border)
    ) {
        Box(
            Modifier.backgroundColor(palette.accent).padding(topBottom = 6.px, leftRight = 12.px)
                .borderRadius(2.px).margin(bottom = 24.px)
        ) {
            SpanText(
                Strings.Project.readmeLabel,
                Modifier.fontFamily(Typography.mono, "monospace").fontSize(0.7.cssRem)
                    .color(palette.bg).textTransform(TextTransform.Uppercase).letterSpacing(1.5.px)
            )
        }
        SpanText(
            repo.name,
            Modifier.fontFamily(Typography.display, "sans-serif").fontSize(2.8.cssRem)
                .fontWeight(FontWeight.Bold).lineHeight(1.15).letterSpacing((-1).px)
                .color(palette.text).margin(bottom = 12.px)
        )
        SpanText(
            "${repo.owner}/${repo.name}",
            Modifier.fontFamily(Typography.mono, "monospace").fontSize(0.95.cssRem).color(palette.textDim)
        )
    }
}
