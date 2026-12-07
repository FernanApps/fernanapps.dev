package dev.fernanapps.data

/** [icon] es una clave que se resuelve a un SVG en [dev.fernanapps.components.common.TechIcons]. */
data class StackItem(
    val name: String,
    val icon: String,
    val highlight: Boolean = false
)

data class StackCategory(
    val title: String,
    val items: List<StackItem>
)
