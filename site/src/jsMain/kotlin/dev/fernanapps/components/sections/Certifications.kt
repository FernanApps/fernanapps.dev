package dev.fernanapps.components.sections

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.components.common.SectionHeader
import dev.fernanapps.components.common.blurFadeIn
import dev.fernanapps.content.SiteContent
import dev.fernanapps.data.Certification
import dev.fernanapps.strings.Strings
import dev.fernanapps.theme.Spacing
import dev.fernanapps.theme.Typography
import dev.fernanapps.toSitePalette
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div

val CertsSectionStyle = CssStyle {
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

@Composable
private fun CertCard(cert: Certification, index: Int) {
    val palette = ColorMode.current.toSitePalette()

    Column(
        ProjectCardStyle.toModifier()
            .fillMaxWidth()
            .height(100.percent)
            .gap(Spacing.sm)
            .blurFadeIn(delay = (0.1 * (index + 1)).s)
    ) {
        SpanText(
            listOfNotNull(cert.issuer, cert.date).joinToString(" · "),
            Modifier
                .fontFamily(Typography.mono, "monospace")
                .fontSize(0.75.cssRem)
                .color(palette.accent)
        )
        SpanText(
            cert.title,
            Modifier
                .fontFamily(Typography.display, "sans-serif")
                .fontSize(1.2.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(palette.text)
        )
        cert.detail?.let {
            SpanText(it, Modifier.fontSize(0.9.cssRem).lineHeight(1.6).color(palette.textSecondary))
        }
        cert.url?.let { url ->
            Link(url, variant = UndecoratedLinkVariant) {
                SpanText(
                    "${Strings.Sections.certsVerify} ${Strings.Article.arrow}",
                    Modifier
                        .fontFamily(Typography.mono, "monospace")
                        .fontSize(0.72.cssRem)
                        .color(palette.accent)
                )
            }
        }
    }
}

@Composable
fun CertificationsSection() {
    if (SiteContent.certifications.isEmpty()) return

    Column(CertsSectionStyle.toModifier().id("certificaciones")) {
        SectionHeader(Strings.Sections.certsNumber, Strings.Sections.certsTitle)

        Div(
            Modifier
                .display(DisplayStyle.Grid)
                .gridTemplateColumns { repeat(autoFit) { minmax(300.px, 1.fr) } }
                .gap(Spacing.lg)
                .toAttrs()
        ) {
            SiteContent.certifications.forEachIndexed { index, cert ->
                CertCard(cert, index)
            }
        }
    }
}
