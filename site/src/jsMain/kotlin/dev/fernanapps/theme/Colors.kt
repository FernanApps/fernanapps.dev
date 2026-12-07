package dev.fernanapps.theme

import com.varabyte.kobweb.compose.ui.graphics.Color

object Colors {
    // Fondos
    val bg = Color.rgb(0x0A0A0A)
    val surface = Color.rgb(0x141414)
    val surfaceHover = Color.rgb(0x1A1A1A)
    val border = Color.rgb(0x2A2A2A)

    // Textos
    val text = Color.rgb(0xF0F0EC)
    val textSecondary = Color.rgb(0x9A9B95)
    val textDim = Color.rgb(0x6B6C66)

    // Acentos
    val accent = Color.rgb(0xC6FD0E)
    val accentDim = Color.rgba(198, 253, 14, 0.15f)

    // Cards (gradientes oscuros)
    val cardBorder = Color.rgb(0x252525)
    val iconBoxBg = Color.rgb(0x161618)
    val iconBoxBorder = Color.rgb(0x2A2A2C)

    // Bloques de codigo
    val codeBg = Color.rgb(0x0C0C0C)
    val codeHeaderBg = Color.rgb(0x1A1A1A)
    val codeText = Color.rgb(0xABB2BF)

    // Syntax highlighting — paleta lima/verde
    object Syntax {
        val keyword = Color.rgb(0xFF7B72)
        val function = Color.rgb(0xC6FD0E)
        val literal = Color.rgb(0xFFA657)
        val comment = Color.rgb(0x6B7280)
        val variable = Color.rgb(0xF0F0EC)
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
        val accent = intArrayOf(198, 253, 14)
        val base = intArrayOf(90, 90, 85)
        val splashBase = intArrayOf(60, 60, 55)
    }

    // Paletas alternativas
    object Nvidia {
        val accent = Color.rgb(0x76B900)
        val accentDim = Color.rgba(118, 185, 0, 0.15f)
    }

    object Mint {
        val accent = Color.rgb(0x9DFF50)
        val accentDim = Color.rgba(157, 255, 80, 0.15f)
    }

    object Teal {
        val accent = Color.rgb(0x5EEAD4)
        val accentDim = Color.rgba(94, 234, 212, 0.15f)
    }
}
