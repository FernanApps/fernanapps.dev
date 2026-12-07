package dev.fernanapps.data

data class RgbColor(val r: Int, val g: Int, val b: Int)

data class ThemeContent(
    val accent: RgbColor,
    val bg: RgbColor,
    val surface: RgbColor,
    val surfaceHover: RgbColor,
    val border: RgbColor,
    val text: RgbColor,
    val textSecondary: RgbColor,
    val textDim: RgbColor,
    val fontDisplay: String,
    val fontMono: String,
    val fontBody: String,
)
