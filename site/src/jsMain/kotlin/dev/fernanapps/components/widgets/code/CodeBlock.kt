package dev.fernanapps.components.widgets.code

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.classNames
import com.varabyte.kobweb.compose.ui.toAttrs
import dev.fernanapps.strings.Strings
import kotlinx.browser.window
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.Code
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Pre
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

private val LANG_NAMES = mapOf(
    "js" to "JavaScript",
    "javascript" to "JavaScript",
    "ts" to "TypeScript",
    "typescript" to "TypeScript",
    "kotlin" to "Kotlin",
    "kt" to "Kotlin",
    "json" to "JSON",
    "bash" to "Bash",
    "sh" to "Bash",
    "sql" to "SQL",
    "yaml" to "YAML",
    "xml" to "XML",
    "html" to "HTML",
    "css" to "CSS",
    "gradle" to "Gradle"
)

private const val COPY_ICON_SVG = """<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" width="14" height="14"><rect x="9" y="9" width="13" height="13" rx="2" ry="2"></rect><path d="M5 15H4a2 2 0 0 1-2-2V4a2 2 0 0 1 2-2h9a2 2 0 0 1 2 2v1"></path></svg>"""

@Composable
fun CodeBlock(text: String, lang: String? = null) {
    var copied by remember { mutableStateOf(false) }
    val langDisplay = lang?.let { LANG_NAMES[it.lowercase()] ?: it.uppercase() } ?: Strings.Article.codeFallback

    Div(Modifier.classNames("code-block").toAttrs()) {
        Div(Modifier.classNames("code-header").toAttrs()) {
            Span(Modifier.classNames("code-lang").toAttrs()) {
                Text(langDisplay)
            }
            Button(
                Modifier
                    .classNames(*(if (copied) arrayOf("code-copy", "copied") else arrayOf("code-copy")))
                    .toAttrs {
                        onClick {
                            window.navigator.clipboard.writeText(text)
                            copied = true
                            window.setTimeout({ copied = false }, 2000)
                        }
                    }
            ) {
                Span(attrs = {
                    ref { el ->
                        el.innerHTML = COPY_ICON_SVG
                        onDispose { }
                    }
                })
                Span {
                    Text(if (copied) Strings.Article.copiedCode else Strings.Article.copyCode)
                }
            }
        }
        Pre {
            Code(attrs = {
                if (lang != null) classes("language-$lang")
                ref { el ->
                    // highlight.js se carga desde CDN en el head; resaltar al montar
                    window.setTimeout({
                        val hljs = js("window.hljs")
                        if (hljs != null) {
                            hljs.highlightElement(el)
                        }
                    }, 0)
                    onDispose { }
                }
            }) {
                Text(text)
            }
        }
    }
}
