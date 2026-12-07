package dev.fernanapps.components.sections

import dev.fernanapps.theme.Colors
import dev.fernanapps.theme.Typography
import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextTransform
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.selectors.hover
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.components.common.SectionHeader
import dev.fernanapps.components.common.TechIcon
import dev.fernanapps.components.common.TechIcons
import dev.fernanapps.content.SiteContent
import dev.fernanapps.data.StackCategory
import dev.fernanapps.data.StackItem
import dev.fernanapps.strings.Strings
import dev.fernanapps.theme.Spacing
import dev.fernanapps.toSitePalette
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div

val StackSectionStyle = CssStyle {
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

val StackItemStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .gap(12.px)
            .padding(topBottom = 10.px, leftRight = 14.px)
            .backgroundColor(colorMode.toSitePalette().bg)
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().border)
            .borderRadius(3.px)
            .fontSize(0.9.cssRem)
            .color(colorMode.toSitePalette().textSecondary)
            .transition(Transition.of("border-color", 0.2.s), Transition.of("color", 0.2.s))
    }
    hover {
        Modifier
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().textDim)
            .color(colorMode.toSitePalette().text)
    }
}

val StackItemHighlightStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .gap(12.px)
            .padding(topBottom = 10.px, leftRight = 14.px)
            .backgroundColor(colorMode.toSitePalette().bg)
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().accent)
            .borderRadius(3.px)
            .fontSize(0.9.cssRem)
            .color(colorMode.toSitePalette().text)
            .transition(Transition.of("border-color", 0.2.s), Transition.of("color", 0.2.s))
    }
}

@Composable
fun StackItemRow(item: StackItem) {
    val palette = ColorMode.current.toSitePalette()

    Div(
        (if (item.highlight) StackItemHighlightStyle else StackItemStyle).toModifier().toAttrs()
    ) {
        TechIcon(
            TechIcons.forKey(item.icon),
            modifier = if (item.highlight) {
                Modifier.styleModifier { property("filter", "drop-shadow(0 0 4px ${palette.accent})") }
            } else Modifier
        )
        SpanText(item.name)
    }
}

@Composable
fun StackCard(category: StackCategory) {
    val palette = ColorMode.current.toSitePalette()

    Div(
        Modifier
            .width(100.percent)
            .display(DisplayStyle.Flex)
            .flexDirection(FlexDirection.Column)
            .padding(32.px)
            .border(1.px, LineStyle.Solid, Colors.cardBorder)
            .borderRadius(4.px)
            .styleModifier { property("background", Colors.Gradients.card150) }
            .toAttrs()
    ) {
        Div(
            Modifier
                .width(100.percent)
                .margin(bottom = 24.px)
                .padding(bottom = 12.px)
                .borderBottom(1.px, LineStyle.Solid, palette.border)
                .toAttrs()
        ) {
            SpanText(
                category.title,
                Modifier
                    .fontFamily(Typography.mono, "monospace")
                    .fontSize(0.75.cssRem)
                    .color(palette.textDim)
                    .textTransform(TextTransform.Uppercase)
                    .letterSpacing(2.px)
            )
        }

        Div(
            Modifier
                .width(100.percent)
                .display(DisplayStyle.Flex)
                .flexDirection(FlexDirection.Column)
                .gap(12.px)
                .toAttrs()
        ) {
            category.items.forEach { item ->
                StackItemRow(item)
            }
        }
    }
}

@Composable
fun StackSection() {
    val palette = ColorMode.current.toSitePalette()

    Column(StackSectionStyle.toModifier().id("stack")) {
        SectionHeader(Strings.Sections.stackNumber, Strings.Sections.stackTitle)

        Div(
            Modifier
                .fillMaxWidth()
                .display(DisplayStyle.Grid)
                .gridTemplateColumns { repeat(autoFit) { minmax(260.px, 1.fr) } }
                .gap(32.px)
                .alignItems(AlignItems.Stretch)
                .toAttrs()
        ) {
            SiteContent.stack.forEach { category ->
                StackCard(category)
            }
        }
    }
}
