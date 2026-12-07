package dev.fernanapps.theme

object Typography {
    // Familias
    const val display = "Space Grotesk"
    const val mono = "JetBrains Mono"
    const val body = "Inter"

    // Tamaños (rem)
    object Size {
        const val hero = "3.5rem"
        const val h1 = "2.5rem"
        const val h2 = "1.8rem"
        const val h3 = "1.4rem"
        const val body = "1rem"
        const val small = "0.875rem"
        const val tag = "0.75rem"
    }

    // Pesos
    object Weight {
        const val normal = 400
        const val medium = 500
        const val bold = 700
    }

    // Line heights
    object LineHeight {
        const val tight = 1.1
        const val normal = 1.6
    }

    // Letter spacing
    object Spacing {
        const val tight = "-0.02em"
        const val normal = "0"
        const val wide = "0.05em"
        const val mono = "0.1em"
    }
}
