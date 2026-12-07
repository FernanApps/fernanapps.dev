package dev.fernanapps.components.sections

import dev.fernanapps.theme.Spacing
import dev.fernanapps.theme.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextTransform
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.foundation.layout.Spacer
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.rememberPageContext
import com.varabyte.kobweb.silk.components.forms.Button
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.breakpoint.displayIfAtLeast
import com.varabyte.kobweb.silk.style.selectors.hover
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.components.common.TechIcon
import dev.fernanapps.components.common.TechIcons
import dev.fernanapps.components.common.fadeSlideDown
import dev.fernanapps.components.common.heartbeat
import dev.fernanapps.content.SiteContent
import dev.fernanapps.routes.Routes
import dev.fernanapps.strings.Strings
import dev.fernanapps.toSitePalette
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div

val NavHeaderStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .position(Position.Fixed)
            .top(0.px)
            .left(0.px)
            .right(0.px)
            .zIndex(100)
            .borderBottom(1.px, LineStyle.Solid, colorMode.toSitePalette().border)
            .styleModifier {
                property("backdrop-filter", "blur(12px)")
                property("-webkit-backdrop-filter", "blur(12px)")
            }
    }
}

// La fila del header (logo + links + acciones)
val NavRowStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .padding(topBottom = 20.px, leftRight = Spacing.sectionSideMobile)
    }
    Breakpoint.MD {
        Modifier.padding(topBottom = 20.px, leftRight = Spacing.sectionSide)
    }
}

// Panel desplegable de navegacion en movil (Div plano: controlamos display por breakpoint)
val MobileMenuStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .display(DisplayStyle.Flex)
            .flexDirection(FlexDirection.Column)
            .padding(topBottom = 8.px, leftRight = Spacing.sectionSideMobile)
            .borderTop(1.px, LineStyle.Solid, colorMode.toSitePalette().border)
    }
    Breakpoint.MD {
        Modifier.display(DisplayStyle.None)
    }
}

val MobileNavLinkStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .padding(topBottom = 14.px)
            .color(colorMode.toSitePalette().textSecondary)
            .fontSize(1.cssRem)
            .transition(Transition.of("color", 0.2.s))
    }
    hover {
        Modifier.color(colorMode.toSitePalette().accent)
    }
}

// Div plano: controlamos display por breakpoint (visible movil, oculto MD+)
val HamburgerStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .justifyContent(JustifyContent.Center)
            .size(40.px)
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().border)
            .borderRadius(2.px)
            .cursor(Cursor.Pointer)
            .color(colorMode.toSitePalette().text)
            .transition(Transition.of("border-color", 0.2.s), Transition.of("color", 0.2.s))
    }
    hover {
        Modifier
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().accent)
            .color(colorMode.toSitePalette().accent)
    }
    Breakpoint.MD {
        Modifier.display(DisplayStyle.None)
    }
}

val NavLinkStyle = CssStyle {
    base {
        Modifier
            .color(colorMode.toSitePalette().textSecondary)
            .fontSize(0.95.cssRem)
            .transition(Transition.of("color", 0.25.s))
    }
    hover {
        Modifier.color(colorMode.toSitePalette().text)
    }
}

@Composable
private fun NavLink(path: String, text: String) {
    Link(
        path,
        text,
        NavLinkStyle.toModifier(),
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant)
    )
}

@Composable
private fun Logo() {
    val palette = ColorMode.current.toSitePalette()
    Link(Routes.home, variant = UndecoratedLinkVariant.then(UncoloredLinkVariant)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            SpanText(
                SiteContent.profile.logo,
                Modifier
                    .fontFamily(Typography.mono, "monospace")
                    .fontSize(1.5.cssRem)
                    .fontWeight(FontWeight.Medium)
                    .color(palette.text)
            )
            SpanText(
                Strings.logoSlash,
                Modifier
                    .fontFamily(Typography.mono, "monospace")
                    .fontSize(1.5.cssRem)
                    .color(palette.accent)
            )
        }
    }
}

val NavContactButtonStyle = CssStyle {
    base {
        Modifier
            .styleModifier { property("height", "auto") }
            .lineHeight(1.6)
            .backgroundColor(colorMode.toSitePalette().accent)
            .color(colorMode.toSitePalette().bg)
            .padding(topBottom = 10.px, leftRight = 20.px)
            .borderRadius(2.px)
            .fontWeight(FontWeight.SemiBold)
            .fontSize(0.85.cssRem)
            .textTransform(TextTransform.Uppercase)
            .letterSpacing(0.5.px)
            .border(0.px)
            .cursor(Cursor.Pointer)
            .transition(Transition.of("transform", 0.2.s), Transition.of("box-shadow", 0.2.s))
    }
    hover {
        Modifier
            .translateY((-1).px)
            .boxShadow(0.px, 6.px, 20.px, color = colorMode.toSitePalette().accentDim)
    }
}

@Composable
private fun ContactButton() {
    val ctx = rememberPageContext()
    Button(
        onClick = { ctx.router.tryRoutingTo(Routes.contact) },
        NavContactButtonStyle.toModifier()
    ) {
        SpanText(Strings.Nav.contact)
    }
}

@Composable
private fun MadeWithCredit() {
    val palette = ColorMode.current.toSitePalette()
    Column(
        Modifier.gap(2.px).displayIfAtLeast(Breakpoint.MD),
        horizontalAlignment = Alignment.End
    ) {
        Row(Modifier.gap(5.px), verticalAlignment = Alignment.CenterVertically) {
            SpanText(
                Strings.Credit.madeWith,
                Modifier
                    .fontFamily(Typography.mono, "monospace")
                    .fontSize(0.62.cssRem)
                    .color(palette.textDim)
            )
            TechIcon(
                TechIcons.heart,
                modifier = Modifier.heartbeat(),
                size = 11.px,
                color = palette.accent
            )
        }
        SpanText(
            Strings.Credit.tech,
            Modifier
                .fontFamily(Typography.mono, "monospace")
                .fontSize(0.62.cssRem)
                .letterSpacing(0.5.px)
                .color(palette.textSecondary)
        )
    }
}

@Composable
private fun HamburgerButton(open: Boolean, onClick: () -> Unit) {
    Div(HamburgerStyle.toModifier().onClick { onClick() }.toAttrs()) {
        // key(open) fuerza recrear el nodo al alternar para que el SVG (via innerHTML) se actualice
        key(open) {
            TechIcon(if (open) TechIcons.close else TechIcons.menu, size = 20.px)
        }
    }
}

@Composable
private fun MobileMenuLink(path: String, text: String, onNavigate: () -> Unit) {
    Link(
        path,
        text,
        MobileNavLinkStyle.toModifier().onClick { onNavigate() },
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant)
    )
}

@Composable
fun NavHeader() {
    val palette = ColorMode.current.toSitePalette()
    var menuOpen by remember { mutableStateOf(false) }

    Column(
        NavHeaderStyle.toModifier()
            .backgroundColor(palette.bg.toRgb().copyf(alpha = 0.85f))
            .fadeSlideDown()
    ) {
        Row(NavRowStyle.toModifier(), verticalAlignment = Alignment.CenterVertically) {
            Logo()
            Spacer()
            Row(
                Modifier.gap(32.px).displayIfAtLeast(Breakpoint.MD),
                verticalAlignment = Alignment.CenterVertically
            ) {
                NavLink(Routes.projects, Strings.Nav.projects)
                NavLink(Routes.experience, Strings.Nav.experience)
                NavLink(Routes.stack, Strings.Nav.stack)
                NavLink(Routes.blog, Strings.Nav.blog)
                NavLink(Routes.about, Strings.Nav.about)
            }
            Spacer()
            Row(Modifier.gap(16.px), verticalAlignment = Alignment.CenterVertically) {
                MadeWithCredit()
                ContactButton()
                HamburgerButton(menuOpen) { menuOpen = !menuOpen }
            }
        }

        if (menuOpen) {
            Div(MobileMenuStyle.toModifier().toAttrs()) {
                MobileMenuLink(Routes.projects, Strings.Nav.projects) { menuOpen = false }
                MobileMenuLink(Routes.experience, Strings.Nav.experience) { menuOpen = false }
                MobileMenuLink(Routes.stack, Strings.Nav.stack) { menuOpen = false }
                MobileMenuLink(Routes.blog, Strings.Nav.blog) { menuOpen = false }
                MobileMenuLink(Routes.about, Strings.Nav.about) { menuOpen = false }
            }
        }
    }
}
