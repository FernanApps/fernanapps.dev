package dev.fernanapps.pages

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.css.TextTransform
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.selectors.hover
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.components.layouts.PageLayoutData
import dev.fernanapps.routes.Routes
import dev.fernanapps.strings.Strings
import dev.fernanapps.theme.Spacing
import dev.fernanapps.theme.Typography
import dev.fernanapps.toSitePalette
import org.jetbrains.compose.web.css.*

val NotFoundButtonStyle = CssStyle {
    base {
        Modifier
            .backgroundColor(colorMode.toSitePalette().accent)
            .color(colorMode.toSitePalette().bg)
            .padding(topBottom = 14.px, leftRight = 28.px)
            .borderRadius(2.px)
            .fontFamily(Typography.mono, "monospace")
            .fontSize(0.85.cssRem)
            .fontWeight(FontWeight.Medium)
            .textTransform(TextTransform.Uppercase)
            .letterSpacing(1.px)
            .cursor(Cursor.Pointer)
            .transition(Transition.of("opacity", 0.2.s), Transition.of("transform", 0.2.s))
    }
    hover {
        Modifier
            .opacity(0.9)
            .translateY((-2).px)
    }
}

@InitRoute
fun initNotFoundPage(ctx: InitRouteContext) {
    ctx.data.add(PageLayoutData(Strings.NotFound.pageTitle))
}

@Page("/404")
@Layout(".components.layouts.PageLayout")
@Composable
fun NotFoundPage() {
    NotFoundContent()
}

@Composable
fun NotFoundContent() {
    val palette = ColorMode.current.toSitePalette()

    Box(
        Modifier
            .fillMaxWidth()
            .minHeight(70.vh)
            .padding(topBottom = Spacing.section, leftRight = Spacing.sectionSideMobile),
        contentAlignment = Alignment.Center
    ) {
        Column(
            Modifier.maxWidth(520.px).gap(20.px),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SpanText(
                Strings.NotFound.code,
                Modifier
                    .fontFamily(Typography.mono, "monospace")
                    .fontSize(4.5.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .color(palette.accent)
                    .lineHeight(1.0)
            )
            SpanText(
                Strings.NotFound.title,
                Modifier
                    .fontFamily(Typography.display, "sans-serif")
                    .fontSize(2.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .color(palette.text)
                    .textAlign(TextAlign.Center)
            )
            SpanText(
                Strings.NotFound.description,
                Modifier
                    .fontSize(1.cssRem)
                    .color(palette.textSecondary)
                    .lineHeight(1.6)
                    .textAlign(TextAlign.Center)
                    .margin(bottom = 12.px)
            )
            Link(Routes.home, variant = UndecoratedLinkVariant) {
                Box(NotFoundButtonStyle.toModifier()) {
                    SpanText(Strings.NotFound.backHome)
                }
            }
        }
    }
}
