package dev.fernanapps.pages

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import dev.fernanapps.components.layouts.PageLayoutData
import dev.fernanapps.components.sections.Hero
import dev.fernanapps.components.sections.Marquee
import dev.fernanapps.components.sections.ProjectsSection
import dev.fernanapps.components.sections.DiferenciadorSection
import dev.fernanapps.components.sections.StackSection
import dev.fernanapps.components.sections.ExperienceSection
import dev.fernanapps.components.sections.CertificationsSection
import dev.fernanapps.components.sections.BlogSection
import dev.fernanapps.components.sections.AboutSection
import dev.fernanapps.components.sections.ContactoSection
import dev.fernanapps.strings.Strings

@InitRoute
fun initHomePage(ctx: InitRouteContext) {
    ctx.data.add(PageLayoutData(Strings.Nav.projects))
}

@Page
@Layout(".components.layouts.PageLayout")
@Composable
fun HomePage() {
    Hero()
    Marquee()
    ProjectsSection()
    DiferenciadorSection()
    ExperienceSection()
    StackSection()
    CertificationsSection()
    BlogSection()
    AboutSection()
    ContactoSection()
}
