package dev.fernanapps.routes

object Routes {
    const val home = "/"
    const val projects = "/#proyectos"
    const val experience = "/#experiencia"
    const val stack = "/#stack"
    const val certs = "/#certificaciones"
    const val blog = "/#blog"
    const val about = "/#sobre-mi"
    const val contact = "/#contacto"
    const val project = "/proyecto"
    const val bio = "/bio"
    fun project(id: String) = "$project?id=$id"
}
