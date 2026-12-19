package dev.fernanapps.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextAlign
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
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.selectors.hover
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.components.common.NeuralCanvas
import dev.fernanapps.components.common.TechIcon
import dev.fernanapps.components.common.TechIcons
import dev.fernanapps.components.common.blurFadeIn
import dev.fernanapps.content.SiteContent
import dev.fernanapps.data.BioLink
import dev.fernanapps.routes.Routes
import dev.fernanapps.strings.Strings
import dev.fernanapps.theme.Colors
import dev.fernanapps.theme.Spacing
import dev.fernanapps.theme.Typography
import dev.fernanapps.toSitePalette
import kotlinx.browser.document
import org.jetbrains.compose.web.css.*

val BioCardStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .padding(topBottom = 16.px, leftRight = 20.px)
            .borderRadius(6.px)
            .styleModifier { property("background", Colors.Gradients.card135) }
            .border(1.px, LineStyle.Solid, Colors.cardBorder)
            .transition(
                Transition.of("border-color", 0.25.s),
                Transition.of("transform", 0.25.s),
                Transition.of("box-shadow", 0.25.s)
            )
    }
    hover {
        Modifier
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().accent)
            .translateY((-2).px)
            .styleModifier {
                property(
                    "box-shadow",
                    "0 8px 28px rgba(0, 0, 0, 0.5), 0 0 0 1px ${colorMode.toSitePalette().accentDim}"
                )
            }
    }
}

val BioHighlightCardStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .padding(topBottom = 18.px, leftRight = 20.px)
            .borderRadius(6.px)
            .styleModifier { property("background", Colors.Gradients.card135) }
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().accent)
            .styleModifier {
                property("box-shadow", "0 0 24px ${colorMode.toSitePalette().accentDim}")
            }
            .transition(
                Transition.of("transform", 0.25.s),
                Transition.of("box-shadow", 0.25.s)
            )
    }
    hover {
        Modifier
            .translateY((-2).px)
            .styleModifier {
                property(
                    "box-shadow",
                    "0 10px 32px rgba(0, 0, 0, 0.55), 0 0 28px ${colorMode.toSitePalette().accentDim}"
                )
            }
    }
}

val BioFooterLinkStyle = CssStyle {
    base {
        Modifier
            .fontFamily(Typography.mono, "monospace")
            .fontSize(0.78.cssRem)
            .color(colorMode.toSitePalette().textDim)
            .transition(Transition.of("color", 0.2.s))
    }
    hover {
        Modifier.color(colorMode.toSitePalette().accent)
    }
}

@Composable
private fun BioLinkCard(item: BioLink, index: Int) {
    val palette = ColorMode.current.toSitePalette()
    val cardMod = if (item.highlight) BioHighlightCardStyle.toModifier() else BioCardStyle.toModifier()

    Link(
        item.url,
        Modifier.fillMaxWidth(),
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant)
    ) {
        Row(
            cardMod
                .gap(16.px)
                .blurFadeIn(delay = (0.06 * (index + 1)).s),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier
                    .size(44.px)
                    .flexShrink(0)
                    .borderRadius(4.px)
                    .backgroundColor(if (item.highlight) palette.accent else Colors.iconBoxBg)
                    .border(1.px, LineStyle.Solid, if (item.highlight) palette.accent else Colors.iconBoxBorder),
                contentAlignment = Alignment.Center
            ) {
                TechIcon(
                    TechIcons.forKey(item.icon),
                    size = 20.px,
                    color = if (item.highlight) palette.bg else palette.accent
                )
            }

            Column(Modifier.gap(4.px).flexGrow(1)) {
                Row(
                    Modifier.gap(8.px).flexWrap(FlexWrap.Wrap),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SpanText(
                        item.title,
                        Modifier
                            .fontFamily(Typography.display, "sans-serif")
                            .fontSize(1.05.cssRem)
                            .fontWeight(FontWeight.Bold)
                            .color(palette.text)
                    )
                    item.badge?.let { badge ->
                        Box(
                            Modifier
                                .backgroundColor(palette.accent)
                                .padding(leftRight = 8.px, topBottom = 3.px)
                                .borderRadius(2.px)
                        ) {
                            SpanText(
                                badge,
                                Modifier
                                    .fontFamily(Typography.mono, "monospace")
                                    .fontSize(0.62.cssRem)
                                    .fontWeight(FontWeight.Medium)
                                    .color(palette.bg)
                                    .textTransform(TextTransform.Uppercase)
                                    .letterSpacing(1.px)
                            )
                        }
                    }
                }
                item.subtitle?.let { sub ->
                    SpanText(
                        sub,
                        Modifier
                            .fontSize(0.84.cssRem)
                            .lineHeight(1.4)
                            .color(palette.textSecondary)
                    )
                }
            }

            Spacer()

            SpanText(
                Strings.Article.arrow,
                Modifier
                    .fontFamily(Typography.mono, "monospace")
                    .fontSize(0.95.cssRem)
                    .color(if (item.highlight) palette.accent else palette.textDim)
            )
        }
    }
}

@Page
@Composable
fun BioPage() {
    val palette = ColorMode.current.toSitePalette()
    val bio = SiteContent.bio

    LaunchedEffect(Unit) {
        document.title = "${SiteContent.profile.name} — ${Strings.Bio.pageTitle}"
    }

    Box(
        Modifier
            .fillMaxWidth()
            .minHeight(100.vh)
            .position(Position.Relative),
        contentAlignment = Alignment.TopCenter
    ) {
        NeuralCanvas()

        Column(
            Modifier
                .fillMaxWidth()
                .maxWidth(500.px)
                .padding(top = 64.px, bottom = 56.px, leftRight = 20.px)
                .gap(Spacing.md),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Avatar / logo de marca
            Box(
                Modifier
                    .size(84.px)
                    .borderRadius(20.px)
                    .backgroundColor(palette.bg)
                    .border(1.px, LineStyle.Solid, palette.accent)
                    .styleModifier {
                        property("box-shadow", "0 0 28px ${palette.accentDim}")
                    }
                    .blurFadeIn(delay = 0.s),
                contentAlignment = Alignment.Center
            ) {
                TechIcon(TechIcons.brandLogo, size = 56.px, color = palette.accent)
            }

            Column(
                Modifier.gap(6.px).margin(top = 4.px, bottom = 12.px).blurFadeIn(delay = 0.05.s),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SpanText(
                    SiteContent.profile.name,
                    Modifier
                        .fontFamily(Typography.display, "sans-serif")
                        .fontSize(1.8.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(palette.text)
                )
                SpanText(
                    bio.handle,
                    Modifier
                        .fontFamily(Typography.mono, "monospace")
                        .fontSize(0.85.cssRem)
                        .color(palette.accent)
                        .letterSpacing(0.5.px)
                )
                SpanText(
                    bio.tagline,
                    Modifier
                        .fontSize(0.92.cssRem)
                        .lineHeight(1.5)
                        .color(palette.textSecondary)
                        .textAlign(TextAlign.Center)
                        .margin(top = 4.px)
                )
            }

            Column(Modifier.fillMaxWidth().gap(12.px)) {
                bio.links.forEachIndexed { index, item ->
                    BioLinkCard(item, index)
                }
            }

            Box(Modifier.margin(top = 24.px)) {
                Link(
                    Routes.home,
                    BioFooterLinkStyle.toModifier(),
                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant)
                ) {
                    SpanText("${SiteContent.profile.logo}${Strings.logoSlash} ${Strings.Bio.fullSite}")
                }
            }
        }
    }
}
