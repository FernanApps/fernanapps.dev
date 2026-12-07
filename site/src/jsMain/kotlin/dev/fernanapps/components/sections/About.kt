package dev.fernanapps.components.sections

import dev.fernanapps.theme.Typography
import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextTransform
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
import dev.fernanapps.components.common.RichTextView
import dev.fernanapps.components.common.SectionHeader
import dev.fernanapps.content.SiteContent
import dev.fernanapps.strings.Strings
import dev.fernanapps.theme.Spacing
import dev.fernanapps.toSitePalette
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.P

val AboutSectionStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .padding(topBottom = Spacing.section, leftRight = Spacing.sectionSideMobile)
            .maxWidth(Spacing.contentMaxWidth)
            .borderTop(1.px, LineStyle.Solid, colorMode.toSitePalette().border)
    }
    Breakpoint.MD {
        Modifier.padding(topBottom = Spacing.section, leftRight = Spacing.sectionSide)
    }
}

// Móvil: una columna. Desktop (MD+): texto 2fr + cards 1fr.
val AboutGridStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .display(DisplayStyle.Grid)
            .gridTemplateColumns { size(1.fr) }
            .gap(32.px)
    }
    Breakpoint.MD {
        Modifier
            .gridTemplateColumns { size(2.fr); size(1.fr) }
            .gap(48.px)
    }
}

@Composable
private fun InfoCard(label: String, title: String, subtitle: String, highlight: Boolean = false) {
    val palette = ColorMode.current.toSitePalette()

    Column(
        Modifier
            .fillMaxWidth()
            .padding(20.px)
            .backgroundColor(palette.surface)
            .border(1.px, LineStyle.Solid, palette.border)
            .borderRadius(4.px)
    ) {
        SpanText(
            label,
            Modifier
                .fontFamily(Typography.mono, "monospace")
                .fontSize(0.7.cssRem)
                .color(palette.textDim)
                .textTransform(TextTransform.Uppercase)
                .letterSpacing(1.5.px)
                .margin(bottom = 8.px)
        )
        SpanText(
            title,
            Modifier
                .fontFamily(Typography.display, "sans-serif")
                .fontSize(1.1.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(if (highlight) palette.accent else palette.text)
                .margin(bottom = 4.px)
        )
        SpanText(
            subtitle,
            Modifier
                .fontSize(0.85.cssRem)
                .color(palette.textDim)
        )
    }
}

@Composable
fun AboutSection() {
    val palette = ColorMode.current.toSitePalette()
    val about = SiteContent.profile.about

    Column(AboutSectionStyle.toModifier().id("sobre-mi")) {
        SectionHeader(Strings.Sections.aboutNumber, Strings.Sections.aboutTitle)

        Div(AboutGridStyle.toAttrs()) {
            Div(Modifier.maxWidth(640.px).toAttrs()) {
                P(
                    Modifier
                        .fontSize(1.4.cssRem)
                        .lineHeight(1.5)
                        .color(palette.text)
                        .margin(top = 0.px, bottom = 20.px)
                        .toAttrs()
                ) {
                    RichTextView(about.lead, baseColor = palette.text)
                }

                about.paragraphs.forEachIndexed { index, paragraph ->
                    val isLast = index == about.paragraphs.lastIndex
                    P(
                        Modifier
                            .fontSize(1.cssRem)
                            .lineHeight(1.7)
                            .color(palette.textSecondary)
                            .margin(top = 0.px, bottom = if (isLast) 0.px else 16.px)
                            .toAttrs()
                    ) {
                        RichTextView(paragraph, baseColor = palette.textSecondary)
                    }
                }
            }

            Column(Modifier.gap(16.px)) {
                about.cards.forEach { card ->
                    InfoCard(card.label, card.value, card.detail, highlight = card.highlight)
                }
            }
        }
    }
}
