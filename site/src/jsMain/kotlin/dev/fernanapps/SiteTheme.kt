package dev.fernanapps

import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.silk.init.InitSilk
import com.varabyte.kobweb.silk.init.InitSilkContext
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import com.varabyte.kobweb.silk.theme.colors.palette.background
import com.varabyte.kobweb.silk.theme.colors.palette.color
import dev.fernanapps.theme.Colors as C

class SitePalette(
    val bg: Color,
    val surface: Color,
    val surfaceHover: Color,
    val border: Color,
    val text: Color,
    val textSecondary: Color,
    val textDim: Color,
    val accent: Color,
    val accentDim: Color,
)

object SitePalettes {
    val dark = SitePalette(
        bg = C.bg,
        surface = C.surface,
        surfaceHover = C.surfaceHover,
        border = C.border,
        text = C.text,
        textSecondary = C.textSecondary,
        textDim = C.textDim,
        accent = C.accent,
        accentDim = C.accentDim,
    )
}

fun ColorMode.toSitePalette(): SitePalette = SitePalettes.dark

@InitSilk
fun initTheme(ctx: InitSilkContext) {
    ctx.theme.palettes.dark.background = C.bg
    ctx.theme.palettes.dark.color = C.text
    ctx.theme.palettes.light.background = C.bg
    ctx.theme.palettes.light.color = C.text
}
