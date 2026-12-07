package dev.fernanapps.theme

import com.varabyte.kobweb.compose.ui.graphics.Color
import dev.fernanapps.content.SiteContent
import dev.fernanapps.data.RgbColor

private fun RgbColor.toColor() = Color.rgb(r, g, b)

object Colors {
    private val t get() = SiteContent.theme

    // Fondos
    val bg get() = t.bg.toColor()
    val surface get() = t.surface.toColor()
    val surfaceHover get() = t.surfaceHover.toColor()
    val border get() = t.border.toColor()

    // Textos
    val text get() = t.text.toColor()
    val textSecondary get() = t.textSecondary.toColor()
    val textDim get() = t.textDim.toColor()

    // Acentos
    val accent get() = t.accent.toColor()
    val accentDim get() = Color.rgba(t.accent.r, t.accent.g, t.accent.b, 0.15f)

    // Cards (gradientes oscuros)
    val cardBorder = Color.rgb(0x252525)
    val iconBoxBg = Color.rgb(0x161618)
    val iconBoxBorder = Color.rgb(0x2A2A2C)

    // Bloques de codigo
    val codeBg = Color.rgb(0x0C0C0C)
    val codeHeaderBg = Color.rgb(0x1A1A1A)
    val codeText = Color.rgb(0xABB2BF)

    // Syntax highlighting
    object Syntax {
        val keyword = Color.rgb(0xFF7B72)
        val function get() = accent
        val literal = Color.rgb(0xFFA657)
        val comment = Color.rgb(0x6B7280)
        val variable get() = text
        val property = Color.rgb(0x7EE787)
        val punctuation = Color.rgb(0x8B949E)
    }

    // Gradientes CSS de las cards
    object Gradients {
        private const val CARD_TOP = "#151515"
        private const val CARD_BOTTOM = "#0c0c0c"
        const val card135 = "linear-gradient(135deg, $CARD_TOP 0%, $CARD_BOTTOM 100%)"
        const val card150 = "linear-gradient(150deg, $CARD_TOP 0%, $CARD_BOTTOM 100%)"
        const val card160 = "linear-gradient(160deg, $CARD_TOP 0%, $CARD_BOTTOM 100%)"
        const val stat150 = "linear-gradient(150deg, $CARD_TOP 0%, $CARD_BOTTOM 60%)"
    }

    // Componentes RGB para los canvas (lerp de colores)
    object CanvasRgb {
        val accent get() = intArrayOf(t.accent.r, t.accent.g, t.accent.b)
        val base = intArrayOf(90, 90, 85)
        val splashBase = intArrayOf(60, 60, 55)
    }
}
