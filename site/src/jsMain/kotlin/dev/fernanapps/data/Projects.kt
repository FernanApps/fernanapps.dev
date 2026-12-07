package dev.fernanapps.data

/** Grupo en el que se muestra el proyecto en la home. */
enum class ProjectGroup { Case, OpenSource }

data class Project(
    val id: String,
    val title: String,
    val description: String,
    val tags: List<String>,
    val group: ProjectGroup = ProjectGroup.OpenSource,
    val github: String? = null,
    val demo: String? = null,
    val badge: String? = null,
    /** Markdown del caso de estudio (content/cases/<id>.md), si existe. */
    val caseStudy: String? = null
)
