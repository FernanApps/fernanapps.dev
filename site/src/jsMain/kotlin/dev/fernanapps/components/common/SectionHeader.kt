package dev.fernanapps.components.common

import dev.fernanapps.theme.Spacing
import dev.fernanapps.theme.Typography
import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.foundation.layout.Spacer
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.breakpoint.displayIfAtLeast
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.toSitePalette
import org.jetbrains.compose.web.css.*

@Composable
fun SectionHeader(
    number: String,
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier
) {
    val palette = ColorMode.current.toSitePalette()

    Row(
        Modifier
            .fillMaxWidth()
            .gap(16.px)
            .alignItems(AlignItems.Baseline)
            .margin(bottom = Spacing.sectionHeaderBottom)
            .blurFadeIn()
            .then(modifier)
    ) {
        SpanText(
            number,
            Modifier
                .fontFamily(Typography.mono, "monospace")
                .fontSize(1.cssRem)
                .color(palette.accent)
        )
        SpanText(
            title,
            Modifier
                .fontFamily(Typography.display, "sans-serif")
                .fontSize(2.cssRem)
                .fontWeight(FontWeight.Bold)
                .letterSpacing((-0.5).px)
                .color(palette.text)
        )
        subtitle?.let {
            Spacer()
            SpanText(
                it,
                Modifier
                    .fontSize(0.95.cssRem)
                    .color(palette.textDim)
                    .displayIfAtLeast(Breakpoint.MD)
            )
        }
    }
}
