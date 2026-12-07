package dev.fernanapps.data

/** Fragmento de texto con estilo opcional (para copy con negritas/acento parcial). */
data class TextRun(
    val text: String,
    val accent: Boolean = false,
    val strong: Boolean = false
)

typealias RichText = List<TextRun>

data class Social(
    val github: String,
    val linkedin: String,
    val email: String
)

data class HeroContent(
    val titleLine1: String,
    val titleLine2: String,
    val titleAccent: String,
    val subtitle: String,
    val ctaPrimary: String,
    val ctaSecondary: String
)

data class ExperienceStat(
    val eyebrow: String,
    val number: String,
    val label: String,
    val description: RichText,
    val tags: List<String>
)

data class DifferentiatorStat(
    val eyebrow: String,
    val label: String,
    val title: String,
    val subtitle: String,
    val description: RichText
)

data class Stats(
    val experience: ExperienceStat,
    val differentiator: DifferentiatorStat
)

data class InfoCardData(
    val label: String,
    val value: String,
    val detail: String,
    val highlight: Boolean = false
)

data class About(
    val lead: RichText,
    val paragraphs: List<RichText>,
    val cards: List<InfoCardData>
)

data class ContactContent(
    val title: String,
    val subtitle: String,
    val ctaEmail: String,
    val ctaGithub: String,
    val ctaLinkedin: String
)

data class FooterContent(
    val copyright: String,
    val builtWith: String
)

data class Profile(
    val name: String,
    val brand: String,
    val role: String,
    val logo: String,
    val splashTop: String,
    val splashBottom: String,
    val social: Social,
    val hero: HeroContent,
    val marquee: List<String>,
    val stats: Stats,
    val about: About,
    val contact: ContactContent,
    val footer: FooterContent,
    val authorRole: String
)
