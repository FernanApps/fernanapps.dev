package dev.fernanapps.components.sections

import dev.fernanapps.theme.Typography
import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.content.SiteContent
import dev.fernanapps.strings.Strings
import dev.fernanapps.theme.Spacing
import dev.fernanapps.toSitePalette
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px

val FooterStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .padding(topBottom = Spacing.xxl)
            .borderTop(1.px, org.jetbrains.compose.web.css.LineStyle.Solid, colorMode.toSitePalette().border)
    }
}

@Composable
fun Footer(modifier: Modifier = Modifier) {
    val palette = ColorMode.current.toSitePalette()

    Box(
        FooterStyle.toModifier().then(modifier),
        contentAlignment = Alignment.Center
    ) {
        Column(
            Modifier.gap(Spacing.md),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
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
            SpanText(
                SiteContent.profile.footer.copyright,
                Modifier
                    .fontSize(0.9.cssRem)
                    .color(palette.textDim)
                    .textAlign(TextAlign.Center)
            )
            SpanText(
                SiteContent.profile.footer.builtWith,
                Modifier
                    .fontFamily(Typography.mono, "monospace")
                    .fontSize(0.75.cssRem)
                    .color(palette.textDim)
                    .opacity(0.6)
                    .textAlign(TextAlign.Center)
            )
        }
    }
}
