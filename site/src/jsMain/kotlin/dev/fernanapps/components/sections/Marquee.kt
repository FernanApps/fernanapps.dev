package dev.fernanapps.components.sections

import dev.fernanapps.theme.Typography
import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.AnimationIterationCount
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.css.TextTransform
import com.varabyte.kobweb.compose.css.WhiteSpace
import com.varabyte.kobweb.compose.css.Width
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.animation.Keyframes
import com.varabyte.kobweb.silk.style.animation.toAnimation
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.components.common.blurFadeIn
import dev.fernanapps.content.SiteContent
import dev.fernanapps.strings.Strings
import dev.fernanapps.toSitePalette
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div

val MarqueeScroll = Keyframes {
    from { Modifier.translateX(0.percent) }
    to { Modifier.translateX((-50).percent) }
}

@Composable
fun Marquee() {
    val palette = ColorMode.current.toSitePalette()

    Div(
        Modifier
            .fillMaxWidth()
            .overflow(Overflow.Hidden)
            .padding(topBottom = 24.px)
            .borderTop(1.px, LineStyle.Solid, palette.border)
            .borderBottom(1.px, LineStyle.Solid, palette.border)
            .backgroundColor(palette.surface)
            .blurFadeIn(0.65.s)
            .toAttrs()
    ) {
        Div(
            Modifier
                .display(DisplayStyle.Flex)
                .gap(48.px)
                .width(Width.MaxContent)
                .animation(
                    MarqueeScroll.toAnimation(
                        duration = 25.s,
                        timingFunction = AnimationTimingFunction.Linear,
                        iterationCount = AnimationIterationCount.Infinite
                    )
                )
                .toAttrs()
        ) {
            repeat(2) {
                SiteContent.profile.marquee.forEach { tech ->
                    SpanText(
                        tech,
                        Modifier
                            .fontFamily(Typography.mono, "monospace")
                            .fontSize(0.9.cssRem)
                            .color(palette.textDim)
                            .whiteSpace(WhiteSpace.NoWrap)
                            .textTransform(TextTransform.Uppercase)
                            .letterSpacing(2.px)
                    )
                    SpanText(Strings.marqueeDot, Modifier.color(palette.accent))
                }
            }
        }
    }
}
