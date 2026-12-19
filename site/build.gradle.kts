import com.varabyte.kobweb.gradle.application.util.configAsKobwebApplication
import groovy.json.JsonSlurper
import kotlinx.html.link
import kotlinx.html.script

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kobweb.application)
    alias(libs.plugins.kobwebx.markdown)
}

group = "dev.fernanapps"
version = "1.0-SNAPSHOT"

// Meta description del index: se lee en configuracion (antes del codegen)
val siteDescription = providers
    .fileContents(rootProject.layout.projectDirectory.file("content/profile.json"))
    .asText
    .map { (JsonSlurper().parseText(it) as Map<*, *>)["description"]?.toString().orEmpty() }

kobweb {
    app {
        index {
            description.set(siteDescription)
            faviconPath.set("/favicon.ico?v=2")
            val fontsHref = providers
                .fileContents(rootProject.layout.projectDirectory.file("content/theme.json"))
                .asText
                .map {
                    val root = JsonSlurper().parseText(it) as Map<*, *>
                    val fonts = root["fonts"] as? Map<*, *>
                    fonts?.get("googleFontsUrl")?.toString().orEmpty()
                }
                .get()
            head.add {
                link(rel = "icon", href = "/favicon.svg?v=2", type = "image/svg+xml")
                if (fontsHref.isNotBlank()) {
                    link(rel = "preconnect", href = "https://fonts.googleapis.com")
                    link(rel = "preconnect", href = "https://fonts.gstatic.com") {
                        attributes["crossorigin"] = ""
                    }
                    link(rel = "stylesheet", href = fontsHref)
                }
                script(src = "https://cdn.jsdelivr.net/gh/highlightjs/cdn-release@11.11.1/build/highlight.min.js") {}
                script(src = "https://cdn.jsdelivr.net/npm/marked@15.0.7/marked.min.js") {}
            }
        }
    }
    markdown {
        defaultLayout.set(".components.layouts.MarkdownLayout")
        handlers {
            code.set { code ->
                val escaped = code.literal.trimEnd()
                    .replace("$", "\${'$'}")
                    .replace("\"\"\"", "\${'\"'}\${'\"'}\${'\"'}")
                val langArg = code.info.takeIf { it.isNotBlank() }
                    ?.split(" ")?.first()
                    ?.let { "\"$it\"" } ?: "null"
                "dev.fernanapps.components.widgets.code.CodeBlock(\"\"\"$escaped\"\"\", lang = $langArg)"
            }
        }
    }
}

// ============================================================
//  Codegen de contenido: content/*.json  ->  SiteContent.kt
//  Toda la data personalizable vive en content/. Editas el
//  JSON y recompilas; el contenido queda dentro del HTML (SEO).
//  Toda la logica va DENTRO del doLast (config cache friendly).
// ============================================================
val generatedContentDir = layout.buildDirectory.dir("generated/content/kotlin")
val generatedResourcesDir = layout.buildDirectory.dir("generated/content/resources")

val syncBlogMarkdown = tasks.register<Sync>("syncBlogMarkdown") {
    from(rootProject.layout.projectDirectory.dir("content/blog")) {
        include("**/*.md")
    }
    into(layout.projectDirectory.dir("src/jsMain/resources/markdown/blog"))
}

val syncContentImages = tasks.register<Sync>("syncContentImages") {
    into(generatedResourcesDir)
    from(rootProject.layout.projectDirectory.dir("content/images")) {
        exclude("**/.gitkeep")
        into("public/images")
    }
}

tasks.matching { it.name == "kobwebxMarkdownProcess" || it.name == "kobwebxMarkdownConvert" }.configureEach {
    dependsOn(syncBlogMarkdown)
}

val generateSiteContent = tasks.register("generateSiteContent") {
    val contentDir = rootProject.layout.projectDirectory.dir("content").asFile
    val outDir = generatedContentDir.get().asFile
    inputs.dir(contentDir)
    outputs.dir(outDir)
    doLast {
        fun kotlinString(value: Any?): String {
            val s = value?.toString() ?: return "null"
            val escaped = s
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\$", "\\\$")
            return "\"$escaped\""
        }

        val slurper = JsonSlurper()
        fun readList(name: String): List<Map<String, Any?>> {
            val f = contentDir.resolve(name)
            require(f.exists()) { "Falta el archivo de contenido: ${f.path}" }
            @Suppress("UNCHECKED_CAST")
            return slurper.parse(f) as List<Map<String, Any?>>
        }
        fun readMap(name: String): Map<String, Any?> {
            val f = contentDir.resolve(name)
            require(f.exists()) { "Falta el archivo de contenido: ${f.path}" }
            @Suppress("UNCHECKED_CAST")
            return slurper.parse(f) as Map<String, Any?>
        }
        @Suppress("UNCHECKED_CAST")
        fun map(v: Any?): Map<String, Any?> = (v as? Map<String, Any?>).orEmpty()
        fun strList(v: Any?): String =
            "listOf(" + (v as? List<Any?>).orEmpty().joinToString(", ") { kotlinString(it) } + ")"
        @Suppress("UNCHECKED_CAST")
        fun richText(v: Any?): String {
            val runs = (v as? List<Map<String, Any?>>).orEmpty().joinToString(", ") { r ->
                val accent = (r["accent"] as? Boolean) ?: false
                val strong = (r["strong"] as? Boolean) ?: false
                "TextRun(${kotlinString(r["t"])}, accent = $accent, strong = $strong)"
            }
            return "listOf($runs)"
        }

        val projects = readList("projects.json")
        val stack = readList("stack.json")
        val profile = readMap("profile.json")

        val sb = StringBuilder()
        sb.appendLine("// Generado por la tarea Gradle `generateSiteContent`. NO editar a mano.")
        sb.appendLine("// Fuente: content/*.json")
        sb.appendLine("package dev.fernanapps.content")
        sb.appendLine()
        sb.appendLine("import dev.fernanapps.data.*")
        sb.appendLine()
        sb.appendLine("object SiteContent {")

        sb.appendLine("    val projects: List<Project> = listOf(")
        projects.forEach { p ->
            val tags = (p["tags"] as? List<Any?>).orEmpty().joinToString(", ") { kotlinString(it) }
            val group = if (p["group"] == "case") "ProjectGroup.Case" else "ProjectGroup.OpenSource"
            // Caso de estudio opcional: content/cases/<id>.md
            val caseFile = contentDir.resolve("cases/${p["id"]}.md")
            val caseStudy = if (caseFile.exists()) caseFile.readText() else null
            sb.appendLine("        Project(")
            sb.appendLine("            id = ${kotlinString(p["id"])},")
            sb.appendLine("            title = ${kotlinString(p["title"])},")
            sb.appendLine("            description = ${kotlinString(p["description"])},")
            sb.appendLine("            tags = listOf($tags),")
            sb.appendLine("            group = $group,")
            sb.appendLine("            github = ${kotlinString(p["github"])},")
            sb.appendLine("            demo = ${kotlinString(p["demo"])},")
            sb.appendLine("            badge = ${kotlinString(p["badge"])},")
            sb.appendLine("            caseStudy = ${kotlinString(caseStudy)},")
            sb.appendLine("        ),")
        }
        sb.appendLine("    )")
        sb.appendLine()

        sb.appendLine("    val experience: List<ExperienceEntry> = listOf(")
        readList("experience.json").forEach { e ->
            sb.appendLine("        ExperienceEntry(")
            sb.appendLine("            role = ${kotlinString(e["role"])},")
            sb.appendLine("            company = ${kotlinString(e["company"])},")
            sb.appendLine("            period = ${kotlinString(e["period"])},")
            sb.appendLine("            summary = ${kotlinString(e["summary"])},")
            sb.appendLine("            highlights = ${strList(e["highlights"])},")
            sb.appendLine("            tags = ${strList(e["tags"])},")
            sb.appendLine("        ),")
        }
        sb.appendLine("    )")
        sb.appendLine()

        sb.appendLine("    val certifications: List<Certification> = listOf(")
        readList("certs.json").forEach { c ->
            sb.appendLine("        Certification(")
            sb.appendLine("            title = ${kotlinString(c["title"])},")
            sb.appendLine("            issuer = ${kotlinString(c["issuer"])},")
            sb.appendLine("            date = ${kotlinString(c["date"])},")
            sb.appendLine("            detail = ${kotlinString(c["detail"])},")
            sb.appendLine("            url = ${kotlinString(c["url"])},")
            sb.appendLine("        ),")
        }
        sb.appendLine("    )")
        sb.appendLine()

        sb.appendLine("    val stack: List<StackCategory> = listOf(")
        stack.forEach { cat ->
            sb.appendLine("        StackCategory(")
            sb.appendLine("            title = ${kotlinString(cat["title"])},")
            sb.appendLine("            items = listOf(")
            @Suppress("UNCHECKED_CAST")
            (cat["items"] as? List<Map<String, Any?>>).orEmpty().forEach { item ->
                val highlight = (item["highlight"] as? Boolean) ?: false
                sb.appendLine("                StackItem(name = ${kotlinString(item["name"])}, icon = ${kotlinString(item["icon"])}, highlight = $highlight),")
            }
            sb.appendLine("            ),")
            sb.appendLine("        ),")
        }
        sb.appendLine("    )")
        sb.appendLine()

        // Profile
        val social = map(profile["social"])
        val hero = map(profile["hero"])
        val stats = map(profile["stats"])
        val exp = map(stats["experience"])
        val diff = map(stats["differentiator"])
        val about = map(profile["about"])
        val contact = map(profile["contact"])
        val footer = map(profile["footer"])
        val author = map(profile["author"])
        val splash = map(profile["splash"])

        sb.appendLine("    val profile: Profile = Profile(")
        sb.appendLine("        name = ${kotlinString(profile["name"])},")
        sb.appendLine("        brand = ${kotlinString(profile["brand"])},")
        sb.appendLine("        role = ${kotlinString(profile["role"])},")
        sb.appendLine("        logo = ${kotlinString(profile["logo"])},")
        sb.appendLine("        splashTop = ${kotlinString(splash["top"])},")
        sb.appendLine("        splashBottom = ${kotlinString(splash["bottom"])},")
        sb.appendLine("        social = Social(")
        sb.appendLine("            github = ${kotlinString(social["github"])},")
        sb.appendLine("            linkedin = ${kotlinString(social["linkedin"])},")
        sb.appendLine("            email = ${kotlinString(social["email"])},")
        sb.appendLine("        ),")
        sb.appendLine("        hero = HeroContent(")
        sb.appendLine("            titleLine1 = ${kotlinString(hero["titleLine1"])},")
        sb.appendLine("            titleLine2 = ${kotlinString(hero["titleLine2"])},")
        sb.appendLine("            titleAccent = ${kotlinString(hero["titleAccent"])},")
        sb.appendLine("            subtitle = ${kotlinString(hero["subtitle"])},")
        sb.appendLine("            ctaPrimary = ${kotlinString(hero["ctaPrimary"])},")
        sb.appendLine("            ctaSecondary = ${kotlinString(hero["ctaSecondary"])},")
        sb.appendLine("        ),")
        sb.appendLine("        marquee = ${strList(profile["marquee"])},")
        sb.appendLine("        stats = Stats(")
        sb.appendLine("            experience = ExperienceStat(")
        sb.appendLine("                eyebrow = ${kotlinString(exp["eyebrow"])},")
        sb.appendLine("                number = ${kotlinString(exp["number"])},")
        sb.appendLine("                label = ${kotlinString(exp["label"])},")
        sb.appendLine("                description = ${richText(exp["description"])},")
        sb.appendLine("                tags = ${strList(exp["tags"])},")
        sb.appendLine("            ),")
        sb.appendLine("            differentiator = DifferentiatorStat(")
        sb.appendLine("                eyebrow = ${kotlinString(diff["eyebrow"])},")
        sb.appendLine("                label = ${kotlinString(diff["label"])},")
        sb.appendLine("                title = ${kotlinString(diff["title"])},")
        sb.appendLine("                subtitle = ${kotlinString(diff["subtitle"])},")
        sb.appendLine("                description = ${richText(diff["description"])},")
        sb.appendLine("            ),")
        sb.appendLine("        ),")
        sb.appendLine("        about = About(")
        sb.appendLine("            lead = ${richText(about["lead"])},")
        sb.appendLine("            paragraphs = listOf(")
        (about["paragraphs"] as? List<Any?>).orEmpty().forEach { p ->
            sb.appendLine("                ${richText(p)},")
        }
        sb.appendLine("            ),")
        sb.appendLine("            cards = listOf(")
        @Suppress("UNCHECKED_CAST")
        (about["cards"] as? List<Map<String, Any?>>).orEmpty().forEach { c ->
            val hl = (c["highlight"] as? Boolean) ?: false
            sb.appendLine("                InfoCardData(label = ${kotlinString(c["label"])}, value = ${kotlinString(c["value"])}, detail = ${kotlinString(c["detail"])}, highlight = $hl),")
        }
        sb.appendLine("            ),")
        sb.appendLine("        ),")
        sb.appendLine("        contact = ContactContent(")
        sb.appendLine("            title = ${kotlinString(contact["title"])},")
        sb.appendLine("            subtitle = ${kotlinString(contact["subtitle"])},")
        sb.appendLine("            ctaEmail = ${kotlinString(contact["ctaEmail"])},")
        sb.appendLine("            ctaGithub = ${kotlinString(contact["ctaGithub"])},")
        sb.appendLine("            ctaLinkedin = ${kotlinString(contact["ctaLinkedin"])},")
        sb.appendLine("        ),")
        sb.appendLine("        footer = FooterContent(")
        sb.appendLine("            copyright = ${kotlinString(footer["copyright"])},")
        sb.appendLine("            builtWith = ${kotlinString(footer["builtWith"])},")
        sb.appendLine("        ),")
        sb.appendLine("        authorRole = ${kotlinString(author["role"])},")
        sb.appendLine("    )")
        sb.appendLine()

        // Articulos del blog: content/blog/*.md (ordenados por fecha descendente)
        val months = mapOf(
            "ene" to 1, "jan" to 1, "feb" to 2, "mar" to 3, "abr" to 4, "apr" to 4,
            "may" to 5, "jun" to 6, "jul" to 7, "ago" to 8, "aug" to 8,
            "sep" to 9, "oct" to 10, "nov" to 11, "dic" to 12, "dec" to 12
        )
        fun dateKey(dateStr: String): Int {
            val parts = dateStr.trim().lowercase().split(Regex("\\s+"))
            if (parts.size == 3) {
                val day = parts[0].toIntOrNull() ?: 0
                val month = months[parts[1].take(3)] ?: 0
                val year = parts[2].toIntOrNull() ?: 0
                return year * 10000 + month * 100 + day
            }
            return 0
        }
        fun parseFrontmatter(text: String): Map<String, String> {
            val lines = text.lines()
            if (lines.firstOrNull()?.trim() != "---") return emptyMap()
            val end = lines.drop(1).indexOfFirst { it.trim() == "---" }
            if (end < 0) return emptyMap()
            return lines.subList(1, end + 1).mapNotNull { line ->
                val idx = line.indexOf(':')
                if (idx <= 0) null
                else {
                    val key = line.substring(0, idx).trim()
                    val value = line.substring(idx + 1).trim().removeSurrounding("\"").removeSurrounding("'")
                    key to value
                }
            }.toMap()
        }
        val blogDir = contentDir.resolve("blog")
        val blogPosts = if (blogDir.exists()) {
            blogDir.listFiles { f -> f.isFile && f.extension == "md" }
                .orEmpty()
                .map { file ->
                    val fm = parseFrontmatter(file.readText())
                    val slug = fm["slug"] ?: file.nameWithoutExtension
                        .replace(Regex("([a-z0-9])([A-Z])"), "$1-$2")
                        .replace(Regex("([A-Z]+)([A-Z][a-z])"), "$1-$2")
                        .lowercase()
                    mapOf(
                        "slug" to slug,
                        "title" to (fm["title"] ?: file.nameWithoutExtension),
                        "excerpt" to (fm["subtitle"] ?: fm["excerpt"] ?: ""),
                        "date" to (fm["date"] ?: ""),
                        "tag" to (fm["tag"] ?: ""),
                        "readTime" to (fm["readTime"] ?: ""),
                    )
                }
                .sortedByDescending { dateKey(it["date"].orEmpty()) }
        } else {
            emptyList()
        }

        sb.appendLine("    val blogPosts: List<BlogPost> = listOf(")
        blogPosts.forEach { post ->
            sb.appendLine("        BlogPost(")
            sb.appendLine("            slug = ${kotlinString(post["slug"])},")
            sb.appendLine("            title = ${kotlinString(post["title"])},")
            sb.appendLine("            excerpt = ${kotlinString(post["excerpt"])},")
            sb.appendLine("            date = ${kotlinString(post["date"])},")
            sb.appendLine("            tag = ${kotlinString(post["tag"])},")
            sb.appendLine("            readTime = ${kotlinString(post["readTime"])},")
            sb.appendLine("        ),")
        }
        sb.appendLine("    )")
        sb.appendLine()

        // Tema (colores y tipografias): content/theme.json
        fun parseHexRgb(hex: Any?, fallback: String): String {
            val clean = (hex?.toString()?.trim()?.takeIf { it.isNotEmpty() } ?: fallback).removePrefix("#")
            val v = clean.toInt(16)
            val r = (v shr 16) and 0xFF
            val g = (v shr 8) and 0xFF
            val b = v and 0xFF
            return "RgbColor($r, $g, $b)"
        }
        val theme = readMap("theme.json")
        val themeColors = map(theme["colors"])
        val themeFonts = map(theme["fonts"])
        sb.appendLine("    val theme: ThemeContent = ThemeContent(")
        sb.appendLine("        accent = ${parseHexRgb(themeColors["accent"], "#C6FD0E")},")
        sb.appendLine("        bg = ${parseHexRgb(themeColors["bg"], "#0A0A0A")},")
        sb.appendLine("        surface = ${parseHexRgb(themeColors["surface"], "#141414")},")
        sb.appendLine("        surfaceHover = ${parseHexRgb(themeColors["surfaceHover"], "#1A1A1A")},")
        sb.appendLine("        border = ${parseHexRgb(themeColors["border"], "#2A2A2A")},")
        sb.appendLine("        text = ${parseHexRgb(themeColors["text"], "#F0F0EC")},")
        sb.appendLine("        textSecondary = ${parseHexRgb(themeColors["textSecondary"], "#9A9B95")},")
        sb.appendLine("        textDim = ${parseHexRgb(themeColors["textDim"], "#6B6C66")},")
        sb.appendLine("        fontDisplay = ${kotlinString(themeFonts["display"] ?: "Space Grotesk")},")
        sb.appendLine("        fontMono = ${kotlinString(themeFonts["mono"] ?: "JetBrains Mono")},")
        sb.appendLine("        fontBody = ${kotlinString(themeFonts["body"] ?: "Inter")},")
        sb.appendLine("    )")
        sb.appendLine()

        // Bio / links para redes sociales: content/bio.json
        val bio = readMap("bio.json")
        sb.appendLine("    val bio: BioContent = BioContent(")
        sb.appendLine("        handle = ${kotlinString(bio["handle"])},")
        sb.appendLine("        tagline = ${kotlinString(bio["tagline"])},")
        sb.appendLine("        links = listOf(")
        @Suppress("UNCHECKED_CAST")
        (bio["links"] as? List<Map<String, Any?>>).orEmpty().forEach { l ->
            val hl = (l["highlight"] as? Boolean) ?: false
            sb.appendLine("            BioLink(")
            sb.appendLine("                title = ${kotlinString(l["title"])},")
            sb.appendLine("                subtitle = ${kotlinString(l["subtitle"])},")
            sb.appendLine("                url = ${kotlinString(l["url"])},")
            sb.appendLine("                icon = ${kotlinString(l["icon"] ?: "globe")},")
            sb.appendLine("                badge = ${kotlinString(l["badge"])},")
            sb.appendLine("                highlight = $hl,")
            sb.appendLine("            ),")
        }
        sb.appendLine("        ),")
        sb.appendLine("    )")
        sb.appendLine("}")

        val target = outDir.resolve("dev/fernanapps/content/SiteContent.kt")
        target.parentFile.mkdirs()
        target.writeText(sb.toString())
    }
}

kotlin {
    // This example is frontend only. However, for a fullstack app, you can uncomment the includeServer parameter
    // and the `jvmMain` source set below.
    configAsKobwebApplication("fernanapps" /*, includeServer = true*/)

    sourceSets {
//        commonMain.dependencies {
//          // Add shared dependencies between JS and JVM here if building a fullstack app
//        }

        jsMain {
            // Codigo generado desde content/*.json e imagenes desde content/images
            kotlin.srcDir(generateSiteContent)
            resources.srcDir(syncContentImages)

            dependencies {
                implementation(libs.compose.runtime)
                implementation(libs.compose.html.core)
                implementation(libs.kobweb.core)
                implementation(libs.kobweb.silk)
                // This default template uses built-in SVG icons, but what's available is limited.
                // Uncomment the following if you want access to a large set of font-awesome icons:
                // implementation(libs.silk.icons.fa)
                implementation(libs.kobwebx.markdown)
            }
        }

        // Uncomment the following if you pass `includeServer = true` into the `configAsKobwebApplication` call.
//        jvmMain.dependencies {
//            compileOnly(libs.kobweb.api) // Provided by Kobweb backend at runtime
//        }
    }
}
