package dev.fernanapps.components.sections

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toAttrs
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.components.common.SectionHeader
import dev.fernanapps.components.common.blurFadeIn
import dev.fernanapps.content.SiteContent
import dev.fernanapps.data.ExperienceEntry
import dev.fernanapps.strings.Strings
import dev.fernanapps.theme.Spacing
import dev.fernanapps.theme.Typography
import dev.fernanapps.toSitePalette
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Li
import org.jetbrains.compose.web.dom.Ul

val ExperienceSectionStyle = CssStyle {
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

// Móvil: periodo arriba del contenido. Desktop (MD+): periodo a la izquierda.
val ExperienceItemStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .display(DisplayStyle.Grid)
            .gridTemplateColumns { size(1.fr) }
            .gap(Spacing.sm)
            .padding(topBottom = Spacing.xl)
            .borderTop(1.px, LineStyle.Solid, colorMode.toSitePalette().border)
    }
    Breakpoint.MD {
        Modifier
            .gridTemplateColumns { size(220.px); size(1.fr) }
            .gap(Spacing.xxl)
    }
}

@Composable
private fun ExperienceItem(entry: ExperienceEntry, index: Int) {
    val palette = ColorMode.current.toSitePalette()

    Div(ExperienceItemStyle.toModifier().blurFadeIn(delay = (0.08 * (index + 1)).s).toAttrs()) {
        SpanText(
            entry.period,
            Modifier
                .fontFamily(Typography.mono, "monospace")
                .fontSize(0.8.cssRem)
                .color(palette.accent)
                .padding(top = 6.px)
        )

        Column(Modifier.gap(Spacing.sm)) {
            SpanText(
                entry.role,
                Modifier
                    .fontFamily(Typography.display, "sans-serif")
                    .fontSize(1.3.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .color(palette.text)
            )
            SpanText(
                entry.company,
                Modifier
                    .fontFamily(Typography.mono, "monospace")
                    .fontSize(0.8.cssRem)
                    .color(palette.textDim)
            )
            SpanText(
                entry.summary,
                Modifier
                    .fontSize(0.95.cssRem)
                    .lineHeight(1.6)
                    .color(palette.textSecondary)
                    .margin(top = Spacing.xs)
            )
            Ul(
                Modifier
                    .margin(0.px)
                    .padding(left = 18.px)
                    .color(palette.textSecondary)
                    .fontSize(0.92.cssRem)
                    .lineHeight(1.6)
                    .toAttrs()
            ) {
                entry.highlights.forEach { Li { SpanText(it) } }
            }
            Row(Modifier.gap(8.px).flexWrap(FlexWrap.Wrap).margin(top = Spacing.xs)) {
                entry.tags.forEach { tag ->
                    Div(ProjectTechTagStyle.toAttrs()) {
                        SpanText(
                            tag,
                            Modifier
                                .fontFamily(Typography.mono, "monospace")
                                .fontSize(0.72.cssRem)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ExperienceSection() {
    Column(ExperienceSectionStyle.toModifier().id("experiencia")) {
        SectionHeader(Strings.Sections.experienceNumber, Strings.Sections.experienceTitle)

        Column(Modifier.fillMaxWidth()) {
            SiteContent.experience.forEachIndexed { index, entry ->
                ExperienceItem(entry, index)
            }
        }
    }
}
