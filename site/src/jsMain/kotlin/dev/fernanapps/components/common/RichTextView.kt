package dev.fernanapps.components.common

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.compose.ui.modifiers.color
import com.varabyte.kobweb.compose.ui.modifiers.fontWeight
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.data.RichText
import dev.fernanapps.toSitePalette

/**
 * Renderiza texto con fragmentos estilados (negrita/acento parcial) desde el JSON.
 * - accent → color de acento
 * - strong → color de texto principal + peso medio
 */
@Composable
fun RichTextView(
    runs: RichText,
    baseColor: Color? = null
) {
    val palette = ColorMode.current.toSitePalette()
    val base = baseColor ?: palette.textSecondary
    runs.forEach { run ->
        val mod = when {
            run.accent -> Modifier.color(palette.accent).fontWeight(FontWeight.Medium)
            run.strong -> Modifier.color(palette.text).fontWeight(FontWeight.Medium)
            else -> Modifier.color(base)
        }
        SpanText(run.text, mod)
    }
}
