package dev.fernanapps.components.sections

import dev.fernanapps.theme.Spacing
import dev.fernanapps.theme.Typography
import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextTransform
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.css.functions.clamp
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.core.rememberPageContext
import com.varabyte.kobweb.silk.components.forms.Button
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.selectors.hover
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.components.common.blurFadeIn
import dev.fernanapps.content.SiteContent
import dev.fernanapps.routes.Routes
import dev.fernanapps.toSitePalette
import com.varabyte.kobweb.compose.ui.toAttrs
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Br
import org.jetbrains.compose.web.dom.Div

val HeroStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .minHeight(100.vh)
            .display(DisplayStyle.Flex)
            .flexDirection(FlexDirection.Column)
            .justifyContent(JustifyContent.Center)
            .padding(top = 140.px, bottom = 80.px, leftRight = Spacing.sectionSideMobile)
            .maxWidth(Spacing.contentMaxWidth)
    }
    Breakpoint.MD {
        Modifier.padding(top = 140.px, bottom = 80.px, leftRight = Spacing.sectionSide)
    }
}

val PrimaryButtonStyle = CssStyle {
    base {
        Modifier
            .styleModifier { property("height", "auto") }
            .lineHeight(1.6)
            .backgroundColor(colorMode.toSitePalette().accent)
            .color(colorMode.toSitePalette().bg)
            .padding(topBottom = 14.px, leftRight = 28.px)
            .borderRadius(3.px)
            .fontWeight(FontWeight.SemiBold)
            .fontSize(0.95.cssRem)
            .textTransform(TextTransform.Uppercase)
            .letterSpacing(0.5.px)
            .border(1.px, LineStyle.Solid, Color.transparent)
            .cursor(Cursor.Pointer)
            .transition(Transition.of("transform", 0.2.s), Transition.of("box-shadow", 0.2.s))
    }
    hover {
        Modifier
            .translateY((-1).px)
            .boxShadow(0.px, 8.px, 24.px, color = colorMode.toSitePalette().accentDim)
    }
}

val SecondaryButtonStyle = CssStyle {
    base {
        Modifier
            .styleModifier { property("height", "auto") }
            .lineHeight(1.6)
            .backgroundColor(Color.transparent)
            .color(colorMode.toSitePalette().text)
            .padding(topBottom = 14.px, leftRight = 28.px)
            .borderRadius(3.px)
            .fontWeight(FontWeight.Medium)
            .fontSize(0.95.cssRem)
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().border)
            .cursor(Cursor.Pointer)
            .transition(Transition.of("border-color", 0.25.s), Transition.of("background", 0.25.s))
    }
    hover {
        Modifier
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().accent)
            .backgroundColor(colorMode.toSitePalette().accentDim)
    }
}

@Composable
fun Hero() {
    val palette = ColorMode.current.toSitePalette()
    val ctx = rememberPageContext()
    val hero = SiteContent.profile.hero

    Column(HeroStyle.toModifier().gap(24.px)) {
        Div(
            Modifier
                .fontFamily(Typography.display, "sans-serif")
                .fontSize(clamp(48.px, 8.vw, 88.px))
                .fontWeight(FontWeight.Bold)
                .lineHeight(0.95)
                .letterSpacing((-2).px)
                .color(palette.text)
                .blurFadeIn(0.2.s)
                .toAttrs()
        ) {
            SpanText(hero.titleLine1)
            Br()
            SpanText(hero.titleLine2)
            SpanText(hero.titleAccent, Modifier.color(palette.accent))
        }

        SpanText(
            hero.subtitle,
            Modifier
                .fontSize(1.25.cssRem)
                .lineHeight(1.6)
                .color(palette.textSecondary)
                .maxWidth(560.px)
                .margin(bottom = 16.px)
                .blurFadeIn(0.35.s)
        )

        Row(
            Modifier.gap(16.px).blurFadeIn(0.5.s),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { ctx.router.tryRoutingTo(Routes.projects) },
                PrimaryButtonStyle.toModifier()
            ) {
                SpanText(hero.ctaPrimary)
            }

            Button(
                onClick = { ctx.router.tryRoutingTo(SiteContent.profile.social.github) },
                SecondaryButtonStyle.toModifier()
            ) {
                SpanText(hero.ctaSecondary)
            }
        }
    }
}
