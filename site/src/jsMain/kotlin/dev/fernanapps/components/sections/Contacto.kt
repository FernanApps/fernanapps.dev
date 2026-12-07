package dev.fernanapps.components.sections

import dev.fernanapps.theme.Typography
import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.css.TextTransform
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.silk.components.forms.Button
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.selectors.hover
import com.varabyte.kobweb.silk.style.toAttrs
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.content.SiteContent
import dev.fernanapps.strings.Strings
import dev.fernanapps.theme.Spacing
import dev.fernanapps.toSitePalette
import kotlinx.browser.window
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div

val ContactoSectionStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .padding(topBottom = Spacing.section, leftRight = Spacing.sectionSideMobile)
            .borderTop(1.px, LineStyle.Solid, colorMode.toSitePalette().border)
            .styleModifier {
                property(
                    "background",
                    "linear-gradient(180deg, ${colorMode.toSitePalette().bg} 0%, ${colorMode.toSitePalette().surface} 100%)"
                )
            }
    }
    Breakpoint.MD {
        Modifier.padding(topBottom = Spacing.section, leftRight = Spacing.sectionSide)
    }
}

val ContactButtonStyle = CssStyle {
    base {
        Modifier
            .styleModifier { property("height", "auto") }
            .lineHeight(1.6)
            .backgroundColor(colorMode.toSitePalette().accent)
            .color(colorMode.toSitePalette().bg)
            .padding(topBottom = 14.px, leftRight = 28.px)
            .borderRadius(4.px)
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
            .translateY((-2).px)
            .boxShadow(0.px, 8.px, 24.px, color = colorMode.toSitePalette().accentDim)
    }
}

// Móvil: botones apilados en columna y centrados. SM+: en fila.
val ContactButtonsStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Flex)
            .flexDirection(FlexDirection.Column)
            .alignItems(AlignItems.Center)
            .gap(16.px)
    }
    Breakpoint.SM {
        Modifier.flexDirection(FlexDirection.Row)
    }
}

val SecondaryContactButtonStyle = CssStyle {
    base {
        Modifier
            .styleModifier { property("height", "auto") }
            .lineHeight(1.6)
            .backgroundColor(Color.transparent)
            .color(colorMode.toSitePalette().text)
            .padding(topBottom = 14.px, leftRight = 28.px)
            .borderRadius(4.px)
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
fun ContactoSection() {
    val palette = ColorMode.current.toSitePalette()
    val contact = SiteContent.profile.contact
    val social = SiteContent.profile.social

    Column(
        ContactoSectionStyle.toModifier().id("contacto"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SpanText(
            Strings.Sections.contactNumber,
            Modifier
                .fontFamily(Typography.mono, "monospace")
                .fontSize(1.cssRem)
                .color(palette.accent)
                .margin(bottom = 16.px)
        )

        SpanText(
            contact.title,
            Modifier
                .fontFamily(Typography.display, "sans-serif")
                .fontSize(3.cssRem)
                .fontWeight(FontWeight.Bold)
                .letterSpacing((-1).px)
                .color(palette.text)
                .margin(bottom = 16.px)
        )

        SpanText(
            contact.subtitle,
            Modifier
                .fontSize(1.1.cssRem)
                .lineHeight(1.6)
                .color(palette.textSecondary)
                .maxWidth(700.px)
                .textAlign(TextAlign.Center)
                .margin(bottom = 40.px)
        )

        Div(ContactButtonsStyle.toAttrs()) {
            Button(
                onClick = { window.open("mailto:${social.email}", "_blank") },
                ContactButtonStyle.toModifier()
            ) {
                SpanText(contact.ctaEmail)
            }

            Button(
                onClick = { window.open(social.github, "_blank") },
                SecondaryContactButtonStyle.toModifier()
            ) {
                SpanText(contact.ctaGithub)
            }

            Button(
                onClick = { window.open(social.linkedin, "_blank") },
                SecondaryContactButtonStyle.toModifier()
            ) {
                SpanText(contact.ctaLinkedin)
            }
        }
    }
}
