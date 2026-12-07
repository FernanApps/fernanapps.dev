package dev.fernanapps.components.common

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.AnimationIterationCount
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.silk.style.animation.Keyframes
import com.varabyte.kobweb.silk.style.animation.toAnimation
import org.jetbrains.compose.web.css.*

val BlurFadeInKeyframes = Keyframes {
    from {
        Modifier
            .opacity(0)
            .translateY(20.px)
            .styleModifier { property("filter", "blur(10px)") }
    }
    to {
        Modifier
            .opacity(1)
            .translateY(0.px)
            .styleModifier { property("filter", "blur(0)") }
    }
}

val FadeSlideDownKeyframes = Keyframes {
    from { Modifier.opacity(0).translateY((-20).px) }
    to { Modifier.opacity(1).translateY(0.px) }
}

// Latido para el corazon del credito "Realizado con ♥"
val HeartbeatKeyframes = Keyframes {
    each(0.percent, 100.percent) { Modifier.scale(1.0) }
    each(15.percent, 35.percent) { Modifier.scale(1.25) }
    25.percent { Modifier.scale(1.1) }
}

@Composable
fun Modifier.heartbeat(): Modifier = animation(
    HeartbeatKeyframes.toAnimation(
        duration = 1.6.s,
        timingFunction = AnimationTimingFunction.EaseInOut,
        iterationCount = AnimationIterationCount.Infinite
    )
)

@Composable
fun Modifier.blurFadeIn(delay: CSSSizeValue<out CSSUnitTime> = 0.s): Modifier = animation(
    BlurFadeInKeyframes.toAnimation(
        duration = 0.9.s,
        timingFunction = AnimationTimingFunction.cubicBezier(0.16, 1.0, 0.3, 1.0),
        delay = delay,
        fillMode = AnimationFillMode.Both
    )
)

@Composable
fun Modifier.fadeSlideDown(): Modifier = animation(
    FadeSlideDownKeyframes.toAnimation(
        duration = 0.8.s,
        timingFunction = AnimationTimingFunction.cubicBezier(0.16, 1.0, 0.3, 1.0),
        fillMode = AnimationFillMode.Both
    )
)
