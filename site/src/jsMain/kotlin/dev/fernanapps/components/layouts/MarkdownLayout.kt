package dev.fernanapps.components.layouts

import dev.fernanapps.theme.Colors
import dev.fernanapps.theme.Spacing
import dev.fernanapps.theme.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontStyle
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.css.TextDecorationLine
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
import com.varabyte.kobweb.core.PageContext
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.data.getValue
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.selectors.hover
import com.varabyte.kobweb.silk.style.toAttrs
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import com.varabyte.kobwebx.markdown.markdown
import dev.fernanapps.content.SiteContent
import dev.fernanapps.data.Blog
import dev.fernanapps.routes.Routes
import dev.fernanapps.strings.Strings
import dev.fernanapps.toSitePalette
import kotlinx.browser.document
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div

class ArticleData(
    val title: String,
    val subtitle: String?,
    val date: String?,
    val tag: String?,
    val readTime: String?
)

@InitRoute
fun initMarkdownLayout(ctx: InitRouteContext) {
    val fm = ctx.markdown!!.frontMatter
    val title = fm["title"]?.singleOrNull()
    require(title != null) { "Markdown file must set \"title\" in frontmatter" }

    ctx.data.add(
        ArticleData(
            title = title,
            subtitle = fm["subtitle"]?.singleOrNull(),
            date = fm["date"]?.singleOrNull(),
            tag = fm["tag"]?.singleOrNull(),
            readTime = fm["readTime"]?.singleOrNull()
        )
    )
}

val ArticleNavStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .position(Position.Fixed)
            .top(0.px)
            .left(0.px)
            .right(0.px)
            .zIndex(100)
            .padding(topBottom = 20.px, leftRight = Spacing.sectionSideMobile)
            .borderBottom(1.px, LineStyle.Solid, colorMode.toSitePalette().border)
            .styleModifier {
                property("backdrop-filter", "blur(12px)")
                property("-webkit-backdrop-filter", "blur(12px)")
            }
    }
    Breakpoint.MD {
        Modifier.padding(topBottom = 20.px, leftRight = Spacing.sectionSide)
    }
}

val BackLinkStyle = CssStyle {
    base {
        Modifier
            .color(colorMode.toSitePalette().textSecondary)
            .fontSize(0.9.cssRem)
            .transition(Transition.of("color", 0.2.s))
    }
    hover {
        Modifier.color(colorMode.toSitePalette().accent)
    }
}

val RelatedCardStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Block)
            .backgroundColor(colorMode.toSitePalette().surface)
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().border)
            .borderRadius(4.px)
            .padding(20.px)
            .transition(Transition.of("border-color", 0.2.s), Transition.of("transform", 0.2.s))
    }
    hover {
        Modifier
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().accent)
            .translateY((-2).px)
    }
}

val MarkdownStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .lineHeight(1.7)
            .overflow { x(Overflow.Hidden) }
            .styleModifier { property("overflow-wrap", "break-word") }
    }

    // Imagenes del README/articulo nunca desbordan el contenedor
    cssRule("img") {
        Modifier.maxWidth(100.percent).styleModifier { property("height", "auto") }
    }

    // Tablas: bordes, header y filas legibles (con scroll interno si son anchas)
    cssRule("table") {
        Modifier
            .display(DisplayStyle.Block)
            .maxWidth(100.percent)
            .overflow { x(Overflow.Auto) }
            .margin(topBottom = 24.px, leftRight = 0.px)
            .fontSize(0.9.cssRem)
            .styleModifier { property("border-collapse", "collapse") }
    }

    cssRule("th") {
        Modifier
            .backgroundColor(colorMode.toSitePalette().surface)
            .color(colorMode.toSitePalette().text)
            .fontFamily(Typography.display, "sans-serif")
            .fontWeight(FontWeight.Bold)
            .textAlign(com.varabyte.kobweb.compose.css.TextAlign.Left)
            .padding(topBottom = 10.px, leftRight = 14.px)
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().border)
    }

    cssRule("td") {
        Modifier
            .color(colorMode.toSitePalette().textSecondary)
            .padding(topBottom = 10.px, leftRight = 14.px)
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().border)
            .styleModifier { property("vertical-align", "top") }
    }

    cssRule("tr:nth-child(even) td") {
        Modifier.backgroundColor(colorMode.toSitePalette().surface.toRgb().copyf(alpha = 0.4f))
    }

    cssRule("h2") {
        Modifier
            .fontFamily(Typography.display, "sans-serif")
            .fontSize(1.6.cssRem)
            .fontWeight(FontWeight.Bold)
            .letterSpacing((-0.5).px)
            .color(colorMode.toSitePalette().text)
            .margin(top = 48.px, bottom = 20.px)
    }

    cssRule("h3") {
        Modifier
            .fontFamily(Typography.display, "sans-serif")
            .fontSize(1.25.cssRem)
            .fontWeight(FontWeight.Bold)
            .color(colorMode.toSitePalette().text)
            .margin(top = 36.px, bottom = 16.px)
    }

    cssRule("p") {
        Modifier
            .fontSize(1.05.cssRem)
            .color(colorMode.toSitePalette().textSecondary)
            .margin(top = 0.px, bottom = 20.px)
    }

    cssRule("strong") {
        Modifier
            .color(colorMode.toSitePalette().text)
            .fontWeight(FontWeight.Medium)
    }

    cssRule("a") {
        Modifier
            .color(colorMode.toSitePalette().accent)
            .textDecorationLine(TextDecorationLine.None)
            .borderBottom(1.px, LineStyle.Solid, colorMode.toSitePalette().accentDim)
            .transition(Transition.of("border-color", 0.2.s))
    }

    cssRule("a:hover") {
        Modifier.borderBottom(1.px, LineStyle.Solid, colorMode.toSitePalette().accent)
    }

    cssRule("ul") {
        Modifier.margin(bottom = 20.px).padding(left = 24.px)
    }

    cssRule("ol") {
        Modifier.margin(bottom = 20.px).padding(left = 24.px)
    }

    cssRule("li") {
        Modifier
            .fontSize(1.05.cssRem)
            .color(colorMode.toSitePalette().textSecondary)
            .margin(bottom = 8.px)
    }

    // Callout (blockquote en markdown)
    cssRule("blockquote") {
        Modifier
            .backgroundColor(colorMode.toSitePalette().accentDim)
            .borderLeft(3.px, LineStyle.Solid, colorMode.toSitePalette().accent)
            .padding(topBottom = 20.px, leftRight = 24.px)
            .margin(topBottom = 32.px, leftRight = 0.px)
            .borderRadius(topLeft = 0.px, topRight = 4.px, bottomRight = 4.px, bottomLeft = 0.px)
    }

    cssRule("blockquote p") {
        Modifier.color(colorMode.toSitePalette().text).margin(0.px)
    }

    // Bloques de codigo
    cssRule("pre") {
        Modifier
            .backgroundColor(Colors.codeBg)
            .border(1.px, LineStyle.Solid, Colors.border)
            .borderRadius(4.px)
            .padding(topBottom = 20.px, leftRight = 24.px)
            .margin(topBottom = 24.px, leftRight = 0.px)
            .overflow { x(Overflow.Auto) }
    }

    cssRule("code") {
        Modifier
            .fontFamily(Typography.mono, "monospace")
            .fontSize(0.85.cssRem)
            .lineHeight(1.7)
            .color(Colors.codeText)
    }

    // Syntax highlighting (highlight.js) — paleta lima/verde
    cssRule(" .hljs-keyword") { Modifier.color(Colors.Syntax.keyword) }
    cssRule(" .hljs-operator") { Modifier.color(Colors.Syntax.keyword) }
    cssRule(" .hljs-title") { Modifier.color(Colors.Syntax.function) }
    cssRule(" .hljs-built_in") { Modifier.color(Colors.Syntax.function) }
    cssRule(" .hljs-string") { Modifier.color(Colors.Syntax.literal) }
    cssRule(" .hljs-number") { Modifier.color(Colors.Syntax.literal) }
    cssRule(" .hljs-comment") {
        Modifier.color(Colors.Syntax.comment).fontStyle(FontStyle.Italic)
    }
    cssRule(" .hljs-variable") { Modifier.color(Colors.Syntax.variable) }
    cssRule(" .hljs-params") { Modifier.color(Colors.Syntax.variable) }
    cssRule(" .hljs-property") { Modifier.color(Colors.Syntax.property) }
    cssRule(" .hljs-attr") { Modifier.color(Colors.Syntax.property) }
    cssRule(" .hljs-punctuation") { Modifier.color(Colors.Syntax.punctuation) }
    cssRule(" .hljs-literal") { Modifier.color(Colors.Syntax.literal) }

    // Codigo inline
    cssRule("p code") {
        Modifier
            .backgroundColor(colorMode.toSitePalette().surface)
            .padding(topBottom = 2.px, leftRight = 6.px)
            .borderRadius(3.px)
            .color(colorMode.toSitePalette().accent)
    }

    cssRule("li code") {
        Modifier
            .backgroundColor(colorMode.toSitePalette().surface)
            .padding(topBottom = 2.px, leftRight = 6.px)
            .borderRadius(3.px)
            .color(colorMode.toSitePalette().accent)
    }

    // Wrapper generado para los bloques con header de lenguaje + copiar
    cssRule(" .code-block") {
        Modifier.margin(topBottom = 24.px, leftRight = 0.px)
    }

    cssRule(" .code-block pre") {
        Modifier
            .margin(0.px)
            .borderRadius(topLeft = 0.px, topRight = 0.px, bottomRight = 4.px, bottomLeft = 4.px)
            .borderTop(0.px, LineStyle.None, Color.transparent)
    }

    cssRule(" .code-header") {
        Modifier
            .display(DisplayStyle.Flex)
            .justifyContent(JustifyContent.SpaceBetween)
            .alignItems(AlignItems.Center)
            .backgroundColor(Colors.codeHeaderBg)
            .border(1.px, LineStyle.Solid, Colors.border)
            .borderRadius(topLeft = 4.px, topRight = 4.px, bottomRight = 0.px, bottomLeft = 0.px)
            .padding(topBottom = 8.px, leftRight = 16.px)
    }

    cssRule(" .code-lang") {
        Modifier
            .fontFamily(Typography.mono, "monospace")
            .fontSize(0.7.cssRem)
            .color(colorMode.toSitePalette().textDim)
            .textTransform(TextTransform.Uppercase)
            .letterSpacing(1.px)
    }

    cssRule(" .code-copy") {
        Modifier
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .gap(6.px)
            .backgroundColor(Color.transparent)
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().border)
            .borderRadius(3.px)
            .padding(topBottom = 4.px, leftRight = 10.px)
            .color(colorMode.toSitePalette().textDim)
            .fontFamily(Typography.mono, "monospace")
            .fontSize(0.7.cssRem)
            .cursor(Cursor.Pointer)
            .transition(Transition.of("border-color", 0.2.s), Transition.of("color", 0.2.s))
    }

    cssRule(" .code-copy:hover") {
        Modifier
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().accent)
            .color(colorMode.toSitePalette().accent)
    }

    cssRule(" .code-copy.copied") {
        Modifier
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().accent)
            .color(colorMode.toSitePalette().accent)
    }

    cssRule(" .code-copy svg") {
        Modifier.size(14.px)
    }

    // Colapso de bloques de codigo largos
    cssRule(" .code-block.collapsed") {
        Modifier.position(Position.Relative)
    }
    cssRule(" .code-block.collapsed pre") {
        Modifier.maxHeight(320.px).overflow { y(Overflow.Hidden) }
    }
    // Gradiente de desvanecido en la parte inferior cuando esta colapsado
    cssRule(" .code-block.collapsed pre::after") {
        Modifier
            .content("")
            .position(Position.Absolute)
            .left(0.px).right(0.px)
            .bottom(40.px)
            .height(80.px)
            .styleModifier {
                property("pointer-events", "none")
                property("background", "linear-gradient(to bottom, transparent, ${Colors.codeBg})")
            }
    }
    // Boton "Mostrar mas / menos"
    cssRule(" .code-more") {
        Modifier
            .display(DisplayStyle.Block)
            .fillMaxWidth()
            .backgroundColor(Colors.codeHeaderBg)
            .border(1.px, LineStyle.Solid, Colors.border)
            .borderRadius(topLeft = 0.px, topRight = 0.px, bottomRight = 4.px, bottomLeft = 4.px)
            .color(colorMode.toSitePalette().accent)
            .fontFamily(Typography.mono, "monospace")
            .fontSize(0.72.cssRem)
            .textTransform(TextTransform.Uppercase)
            .letterSpacing(0.5.px)
            .padding(topBottom = 10.px)
            .cursor(Cursor.Pointer)
            .transition(Transition.of("background-color", 0.2.s))
    }
    cssRule(" .code-more:hover") {
        Modifier.backgroundColor(colorMode.toSitePalette().surface)
    }
    // Cuando NO esta colapsado, el pre lleva bordes redondeados abajo solo si no hay boton
    cssRule(" .code-block:not(.collapsed) .code-more") {
        Modifier.borderRadius(0.px)
    }
}

@Composable
private fun ArticleNav() {
    val palette = ColorMode.current.toSitePalette()

    Row(
        ArticleNavStyle.toModifier()
            .backgroundColor(palette.bg.toRgb().copyf(alpha = 0.8f)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Link(Routes.home, variant = UndecoratedLinkVariant.then(UncoloredLinkVariant)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SpanText(
                    SiteContent.profile.logo,
                    Modifier
                        .fontFamily(Typography.mono, "monospace")
                        .fontSize(1.5.cssRem)
                        .fontWeight(FontWeight.Medium)
                        .color(palette.text)
                )
                SpanText(
                    Strings.logoSlash,
                    Modifier
                        .fontFamily(Typography.mono, "monospace")
                        .fontSize(1.5.cssRem)
                        .color(palette.accent)
                )
            }
        }
        Spacer()
        Link(
            Routes.blog,
            BackLinkStyle.toModifier(),
            variant = UndecoratedLinkVariant.then(UncoloredLinkVariant)
        ) {
            SpanText("${Strings.Article.backArrow} ${Strings.Article.backToArticles}")
        }
    }
}

@Composable
private fun ArticleHeader(article: ArticleData) {
    val palette = ColorMode.current.toSitePalette()

    Column(
        Modifier
            .fillMaxWidth()
            .margin(bottom = 48.px)
            .padding(bottom = 32.px)
            .borderBottom(1.px, LineStyle.Solid, palette.border)
    ) {
        Row(
            Modifier.gap(16.px).margin(bottom = 24.px),
            verticalAlignment = Alignment.CenterVertically
        ) {
            article.tag?.let { tag ->
                Box(
                    Modifier
                        .backgroundColor(palette.accent)
                        .padding(topBottom = 6.px, leftRight = 12.px)
                        .borderRadius(2.px)
                ) {
                    SpanText(
                        tag,
                        Modifier
                            .fontFamily(Typography.mono, "monospace")
                            .fontSize(0.7.cssRem)
                            .color(palette.bg)
                            .textTransform(TextTransform.Uppercase)
                            .letterSpacing(1.5.px)
                    )
                }
            }
            article.date?.let { date ->
                SpanText(
                    date,
                    Modifier
                        .fontFamily(Typography.mono, "monospace")
                        .fontSize(0.8.cssRem)
                        .color(palette.textDim)
                )
            }
            article.readTime?.let { readTime ->
                SpanText(
                    "· $readTime",
                    Modifier
                        .fontFamily(Typography.mono, "monospace")
                        .fontSize(0.8.cssRem)
                        .color(palette.textDim)
                )
            }
        }

        SpanText(
            article.title,
            Modifier
                .fontFamily(Typography.display, "sans-serif")
                .fontSize(2.8.cssRem)
                .fontWeight(FontWeight.Bold)
                .lineHeight(1.15)
                .letterSpacing((-1).px)
                .color(palette.text)
                .margin(bottom = 20.px)
        )

        article.subtitle?.let { subtitle ->
            SpanText(
                subtitle,
                Modifier
                    .fontSize(1.2.cssRem)
                    .lineHeight(1.6)
                    .color(palette.textSecondary)
            )
        }
    }
}

@Composable
private fun ArticleFooter(currentPath: String) {
    val palette = ColorMode.current.toSitePalette()

    Column(
        Modifier
            .fillMaxWidth()
            .margin(top = 64.px)
            .padding(top = 32.px)
            .borderTop(1.px, LineStyle.Solid, palette.border)
    ) {
        // Author card
        Row(
            Modifier
                .fillMaxWidth()
                .gap(20.px)
                .backgroundColor(palette.surface)
                .border(1.px, LineStyle.Solid, palette.border)
                .borderRadius(4.px)
                .padding(24.px),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier
                    .size(64.px)
                    .backgroundColor(palette.accentDim)
                    .borderRadius(4.px)
                    .flexShrink(0),
                contentAlignment = Alignment.Center
            ) {
                SpanText(
                    SiteContent.profile.logo,
                    Modifier
                        .fontFamily(Typography.display, "sans-serif")
                        .fontSize(1.5.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(palette.accent)
                )
            }
            Column {
                SpanText(
                    SiteContent.profile.name,
                    Modifier
                        .fontFamily(Typography.display, "sans-serif")
                        .fontSize(1.1.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(palette.text)
                        .margin(bottom = 4.px)
                )
                SpanText(
                    SiteContent.profile.authorRole,
                    Modifier
                        .fontSize(0.9.cssRem)
                        .color(palette.textSecondary)
                )
            }
        }

        // Related posts
        val related = Blog.posts.filter { !currentPath.endsWith(it.slug) }.take(2)
        if (related.isNotEmpty()) {
            Column(Modifier.fillMaxWidth().margin(top = 64.px)) {
                SpanText(
                    Strings.Article.relatedTitle,
                    Modifier
                        .fontFamily(Typography.display, "sans-serif")
                        .fontSize(1.25.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(palette.text)
                        .margin(bottom = 24.px)
                )
                Div(
                    Modifier
                        .fillMaxWidth()
                        .display(DisplayStyle.Grid)
                        .gridTemplateColumns { repeat(2) { size(1.fr) } }
                        .gap(16.px)
                        .toAttrs()
                ) {
                    related.forEach { post ->
                        Link(
                            "/blog/${post.slug}",
                            RelatedCardStyle.toModifier(),
                            variant = UndecoratedLinkVariant.then(UncoloredLinkVariant)
                        ) {
                            Column {
                                SpanText(
                                    post.tag,
                                    Modifier
                                        .fontFamily(Typography.mono, "monospace")
                                        .fontSize(0.65.cssRem)
                                        .color(palette.accent)
                                        .textTransform(TextTransform.Uppercase)
                                        .letterSpacing(1.px)
                                        .margin(bottom = 8.px)
                                )
                                SpanText(
                                    post.title,
                                    Modifier
                                        .fontFamily(Typography.display, "sans-serif")
                                        .fontSize(1.cssRem)
                                        .lineHeight(1.4)
                                        .color(palette.text)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
@Layout
fun MarkdownLayout(ctx: PageContext, content: @Composable () -> Unit) {
    val article = ctx.data.getValue<ArticleData>()
    val palette = ColorMode.current.toSitePalette()

    LaunchedEffect(article.title) {
        document.title = "${article.title} — ${SiteContent.profile.name}"
    }

    Column(Modifier.fillMaxWidth().minHeight(100.vh).backgroundColor(palette.bg)) {
        ArticleNav()

        Column(
            Modifier
                .fillMaxWidth()
                .maxWidth(Spacing.articleMaxWidth)
                .align(Alignment.CenterHorizontally)
                .padding(top = 140.px, leftRight = 24.px, bottom = 80.px)
        ) {
            ArticleHeader(article)

            Div(MarkdownStyle.toAttrs { id("article-content") }) {
                content()
            }

            ArticleFooter(ctx.route.path)
        }
    }
}
