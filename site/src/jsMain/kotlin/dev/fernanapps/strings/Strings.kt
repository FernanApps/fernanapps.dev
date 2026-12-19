package dev.fernanapps.strings

/**
 * Etiquetas de interfaz (no personalizables por contenido).
 * Los datos del sitio viven en la carpeta content (JSON) y se exponen en
 * dev.fernanapps.content.SiteContent.
 */
object Strings {
    const val logoSlash = "/"
    const val marqueeDot = "·"

    object Nav {
        const val projects = "Proyectos"
        const val experience = "Experiencia"
        const val stack = "Stack"
        const val blog = "Blog"
        const val about = "Sobre mí"
        const val contact = "Contacto"
    }

    object Credit {
        const val madeWith = "Realizado con"
        const val tech = "Kotlin + Kobweb"
    }

    object Sections {
        const val projectsNumber = "01"
        const val projectsTitle = "Proyectos destacados"
        const val projectsCases = "Casos de estudio"
        const val projectsCasesNote = "Proyectos de clientes: el código es privado, el caso no."
        const val projectsOss = "Open source"
        const val statsNumber = "02"
        const val statsTitle = "Lo que me diferencia"
        const val experienceNumber = "03"
        const val experienceTitle = "Experiencia"
        const val stackNumber = "04"
        const val stackTitle = "Stack & herramientas"
        const val certsNumber = "05"
        const val certsTitle = "Certificaciones"
        const val certsVerify = "Verificar"
        const val blogNumber = "06"
        const val blogTitle = "Artículos"
        const val blogSubtitle = "Lo que aprendo, lo comparto"
        const val aboutNumber = "07"
        const val aboutTitle = "Sobre mí"
        const val contactNumber = "08"
    }

    object Article {
        const val backToArticles = "Volver a artículos"
        const val relatedTitle = "Otros artículos"
        const val copyCode = "Copiar"
        const val copiedCode = "Copiado!"
        const val codeFallback = "CODE"
        const val showMore = "Mostrar más"
        const val showLess = "Mostrar menos"
        const val arrow = "→"
        const val backArrow = "←"
    }

    object Project {
        const val backToProjects = "Volver a proyectos"
        const val sourceCode = "Código fuente"
        const val readmeLabel = "README"
        const val viewReadme = "Ver README"
        const val viewCase = "Ver caso"
        const val caseLabel = "Caso de estudio"
        const val loading = "Cargando…"
        const val noRepo = "Este proyecto no tiene repositorio para mostrar."
        const val loadError = "No se pudo cargar el README del repositorio."
    }

    object NotFound {
        const val pageTitle = "404"
        const val code = "404"
        const val title = "Página no encontrada"
        const val description = "El enlace que buscas no existe o fue movido."
        const val backHome = "Volver al inicio"
    }

    object Bio {
        const val pageTitle = "Links"
        const val fullSite = "Ir al portafolio completo"
    }
}
