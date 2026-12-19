package dev.fernanapps.data

data class BioLink(
    val title: String,
    val subtitle: String? = null,
    val url: String,
    val icon: String = "globe",
    val badge: String? = null,
    val highlight: Boolean = false
)

data class BioContent(
    val handle: String,
    val tagline: String,
    val links: List<BioLink>
)
