package dev.fernanapps.components.sections

import dev.fernanapps.theme.Colors
import dev.fernanapps.theme.Typography
import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextTransform
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.components.common.RichTextView
import dev.fernanapps.components.common.SectionHeader
import dev.fernanapps.components.common.TechIcon
import dev.fernanapps.components.common.TechIcons
import dev.fernanapps.components.common.blurFadeIn
import dev.fernanapps.content.SiteContent
import dev.fernanapps.strings.Strings
import dev.fernanapps.theme.Spacing
import dev.fernanapps.toSitePalette
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.P

val DiferenciadorSectionStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .padding(topBottom = 100.px, leftRight = Spacing.sectionSideMobile)
            .maxWidth(Spacing.contentMaxWidth)
    }
    Breakpoint.MD {
        Modifier.padding(topBottom = 100.px, leftRight = Spacing.sectionSide)
    }
}

private fun StatCardModifier() = Modifier
    .padding(48.px)
    .border(1.px, LineStyle.Solid, Colors.cardBorder)
    .borderRadius(4.px)
    .styleModifier { property("background", Colors.Gradients.stat150) }

@Composable
private fun Eyebrow(text: String) {
    val palette = ColorMode.current.toSitePalette()
    Box(
        Modifier
            .backgroundColor(palette.accent)
            .padding(leftRight = 12.px, topBottom = 6.px)
            .borderRadius(2.px)
            .margin(bottom = 32.px)
    ) {
        SpanText(
            text,
            Modifier
                .fontFamily(Typography.mono, "monospace")
                .fontSize(0.7.cssRem)
                .color(palette.bg)
                .textTransform(TextTransform.Uppercase)
                .letterSpacing(1.5.px)
        )
    }
}

@Composable
fun ExperienciaCard() {
    val palette = ColorMode.current.toSitePalette()
    val exp = SiteContent.profile.stats.experience

    Column(StatCardModifier().blurFadeIn(0.15.s), horizontalAlignment = Alignment.Start) {
        Eyebrow(exp.eyebrow)

        SpanText(
            exp.number,
            Modifier
                .fontFamily(Typography.display, "sans-serif")
                .fontSize(6.cssRem)
                .fontWeight(FontWeight.Bold)
                .lineHeight(0.85)
                .letterSpacing((-4).px)
                .color(palette.text)
                .margin(bottom = 8.px)
        )

        SpanText(
            exp.label,
            Modifier
                .fontSize(1.1.cssRem)
                .color(palette.textSecondary)
                .margin(bottom = 20.px)
        )

        P(
            Modifier
                .fontSize(0.95.cssRem)
                .lineHeight(1.6)
                .color(palette.textDim)
                .maxWidth(400.px)
                .margin(0.px)
                .toAttrs()
        ) {
            RichTextView(exp.description, baseColor = palette.textDim)
        }

        Row(Modifier.gap(10.px).flexWrap(FlexWrap.Wrap).margin(top = 24.px)) {
            exp.tags.forEach { tag ->
                Box(
                    Modifier
                        .border(1.px, LineStyle.Solid, palette.border)
                        .padding(leftRight = 14.px, topBottom = 8.px)
                        .borderRadius(2.px)
                ) {
                    SpanText(
                        tag,
                        Modifier
                            .fontFamily(Typography.mono, "monospace")
                            .fontSize(0.72.cssRem)
                            .color(palette.textSecondary)
                    )
                }
            }
        }
    }
}

@Composable
fun DiferenciadorCard() {
    val palette = ColorMode.current.toSitePalette()
    val diff = SiteContent.profile.stats.differentiator

    Column(StatCardModifier().blurFadeIn(0.25.s), horizontalAlignment = Alignment.Start) {
        Eyebrow(diff.eyebrow)

        Row(
            Modifier.gap(12.px).margin(bottom = 20.px),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier
                    .size(48.px)
                    .backgroundColor(Colors.iconBoxBg)
                    .border(1.px, LineStyle.Solid, Colors.iconBoxBorder)
                    .borderRadius(4.px)
                    .color(palette.accent),
                contentAlignment = Alignment.Center
            ) {
                TechIcon(TechIcons.terminal, size = 24.px)
            }
            SpanText(diff.label, Modifier.color(palette.textDim))
        }

        SpanText(
            diff.title,
            Modifier
                .fontFamily(Typography.display, "sans-serif")
                .fontSize(1.8.cssRem)
                .fontWeight(FontWeight.Bold)
                .letterSpacing((-0.5).px)
                .color(palette.text)
                .margin(bottom = 8.px)
        )

        SpanText(
            diff.subtitle,
            Modifier
                .fontFamily(Typography.mono, "monospace")
                .fontSize(0.85.cssRem)
                .color(palette.accent)
                .letterSpacing(0.5.px)
                .margin(bottom = 20.px)
        )

        P(
            Modifier
                .fontSize(0.95.cssRem)
                .lineHeight(1.6)
                .color(palette.textDim)
                .maxWidth(400.px)
                .margin(0.px)
                .toAttrs()
        ) {
            RichTextView(diff.description, baseColor = palette.textDim)
        }
    }
}

@Composable
fun DiferenciadorSection() {
    Column(DiferenciadorSectionStyle.toModifier().id("diferenciador")) {
        SectionHeader(Strings.Sections.statsNumber, Strings.Sections.statsTitle)

        Div(
            Modifier
                .fillMaxWidth()
                .display(DisplayStyle.Grid)
                .gridTemplateColumns { repeat(autoFit) { minmax(300.px, 1.fr) } }
                .gap(24.px)
                .toAttrs()
        ) {
            ExperienciaCard()
            DiferenciadorCard()
        }
    }
}
