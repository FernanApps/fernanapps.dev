package dev.fernanapps.components.sections

import dev.fernanapps.theme.Colors
import dev.fernanapps.theme.Typography
import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextTransform
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.selectors.hover
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.components.common.SectionHeader
import dev.fernanapps.components.common.blurFadeIn
import dev.fernanapps.data.Project
import dev.fernanapps.data.ProjectGroup
import dev.fernanapps.routes.Routes
import dev.fernanapps.content.SiteContent
import dev.fernanapps.strings.Strings
import dev.fernanapps.theme.Spacing
import dev.fernanapps.toSitePalette
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div

val ProjectsSectionStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .padding(topBottom = Spacing.section, leftRight = Spacing.sectionSideMobile)
            .maxWidth(Spacing.contentMaxWidth)
    }
    Breakpoint.MD {
        Modifier.padding(topBottom = Spacing.section, leftRight = Spacing.sectionSide)
    }
}

val ProjectCardStyle = CssStyle {
    base {
        Modifier
            .position(Position.Relative)
            .padding(Spacing.xl)
            .borderRadius(4.px)
            .styleModifier { property("background", Colors.Gradients.card135) }
            .border(1.px, LineStyle.Solid, Colors.cardBorder)
            .transition(
                Transition.of("border-color", 0.3.s),
                Transition.of("transform", 0.3.s),
                Transition.of("box-shadow", 0.3.s)
            )
    }
    hover {
        Modifier
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().accent)
            .translateY((-2).px)
            .styleModifier {
                property(
                    "box-shadow",
                    "0 8px 32px rgba(0, 0, 0, 0.5), 0 0 0 1px ${colorMode.toSitePalette().accentDim}"
                )
            }
    }
    cssRule("::before") {
        Modifier
            .content("")
            .position(Position.Absolute)
            .top(0.px)
            .left(0.px)
            .right(0.px)
            .height(1.px)
            .styleModifier {
                property(
                    "background",
                    "linear-gradient(90deg, transparent, ${colorMode.toSitePalette().accentDim}, transparent)"
                )
            }
            .opacity(0)
            .transition(Transition.of("opacity", 0.3.s))
    }
    cssRule(":hover::before") {
        Modifier.opacity(1)
    }
}

val ProjectTechTagStyle = CssStyle {
    base {
        Modifier
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().border)
            .padding(leftRight = 12.px, topBottom = 6.px)
            .borderRadius(2.px)
            .transition(Transition.of("border-color", 0.2.s), Transition.of("color", 0.2.s))
            .color(colorMode.toSitePalette().textSecondary)
    }
    hover {
        Modifier
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().textDim)
            .color(colorMode.toSitePalette().text)
    }
}

@Composable
fun ProjectCard(project: Project, index: Int = 0) {
    // Con repo o caso de estudio: la card enlaza a su pagina. Sin ninguno: card estatica.
    if (project.hasPage) {
        Link(Routes.project(project.id), variant = UndecoratedLinkVariant) {
            ProjectCardBody(project, index)
        }
    } else {
        ProjectCardBody(project, index)
    }
}

@Composable
private fun ProjectCardBody(project: Project, index: Int) {
    val palette = ColorMode.current.toSitePalette()

    Column(
        ProjectCardStyle.toModifier()
            .fillMaxWidth()
            .height(100.percent)
            .gap(Spacing.md)
            .blurFadeIn(delay = (0.1 * (index + 1)).s)
    ) {
        project.badge?.let { badge ->
            Box(
                Modifier
                    .backgroundColor(palette.accent)
                    .padding(leftRight = 12.px, topBottom = 6.px)
                    .borderRadius(2.px)
            ) {
                SpanText(
                    badge,
                    Modifier
                        .fontFamily(Typography.mono, "monospace")
                        .fontSize(0.7.cssRem)
                        .fontWeight(FontWeight.Medium)
                        .color(palette.bg)
                        .textTransform(TextTransform.Uppercase)
                        .letterSpacing(1.5.px)
                )
            }
        }

        SpanText(
            project.title,
            Modifier
                .fontFamily(Typography.display, "sans-serif")
                .fontSize(1.4.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(palette.text)
        )

        SpanText(
            project.description,
            Modifier
                .fontSize(0.95.cssRem)
                .lineHeight(1.6)
                .color(palette.textSecondary)
        )

        Row(Modifier.gap(8.px).flexWrap(FlexWrap.Wrap)) {
            project.tags.forEach { tag ->
                Box(ProjectTechTagStyle.toModifier()) {
                    SpanText(
                        tag,
                        Modifier
                            .fontFamily(Typography.mono, "monospace")
                            .fontSize(0.72.cssRem)
                    )
                }
            }
        }

        // Indicador de que la card abre el caso de estudio o el README del repo
        if (project.hasPage) {
            val label = if (project.caseStudy != null) Strings.Project.viewCase else Strings.Project.viewReadme
            SpanText(
                "$label ${Strings.Article.arrow}",
                Modifier
                    .fontFamily(Typography.mono, "monospace")
                    .fontSize(0.72.cssRem)
                    .color(palette.accent)
                    .margin(top = 4.px)
            )
        }
    }
}

private val Project.hasPage get() = github != null || caseStudy != null

@Composable
private fun ProjectGroupTitle(title: String, note: String? = null) {
    val palette = ColorMode.current.toSitePalette()
    Row(
        Modifier.fillMaxWidth().gap(16.px).flexWrap(FlexWrap.Wrap)
            .alignItems(AlignItems.Baseline).margin(bottom = Spacing.lg)
    ) {
        SpanText(
            title,
            Modifier
                .fontFamily(Typography.mono, "monospace")
                .fontSize(0.8.cssRem)
                .color(palette.accent)
                .textTransform(TextTransform.Uppercase)
                .letterSpacing(1.5.px)
        )
        note?.let {
            SpanText(it, Modifier.fontSize(0.85.cssRem).color(palette.textDim))
        }
    }
}

@Composable
private fun ProjectGrid(projects: List<Project>) {
    Div(
        Modifier
            .display(DisplayStyle.Grid)
            .gridTemplateColumns { repeat(autoFit) { minmax(340.px, 1.fr) } }
            .gap(Spacing.lg)
            .toAttrs()
    ) {
        projects.forEachIndexed { index, project ->
            ProjectCard(project, index)
        }
    }
}

@Composable
fun ProjectsSection() {
    val cases = SiteContent.projects.filter { it.group == ProjectGroup.Case }
    val openSource = SiteContent.projects.filter { it.group == ProjectGroup.OpenSource }

    Column(ProjectsSectionStyle.toModifier().id("proyectos")) {
        SectionHeader(Strings.Sections.projectsNumber, Strings.Sections.projectsTitle)

        if (cases.isNotEmpty()) {
            ProjectGroupTitle(Strings.Sections.projectsCases, Strings.Sections.projectsCasesNote)
            ProjectGrid(cases)
        }
        if (openSource.isNotEmpty()) {
            Div(Modifier.height(Spacing.xl).toAttrs())
            ProjectGroupTitle(Strings.Sections.projectsOss)
            ProjectGrid(openSource)
        }
    }
}
