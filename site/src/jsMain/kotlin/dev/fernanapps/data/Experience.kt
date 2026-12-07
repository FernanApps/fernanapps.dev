package dev.fernanapps.data

data class ExperienceEntry(
    val role: String,
    val company: String,
    val period: String,
    val summary: String,
    val highlights: List<String>,
    val tags: List<String>
)

data class Certification(
    val title: String,
    val issuer: String,
    val date: String? = null,
    val detail: String? = null,
    val url: String? = null
)
