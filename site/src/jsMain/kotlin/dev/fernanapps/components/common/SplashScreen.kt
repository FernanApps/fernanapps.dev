package dev.fernanapps.components.common

import dev.fernanapps.theme.Colors
import dev.fernanapps.theme.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.content.SiteContent
import dev.fernanapps.toSitePalette
import kotlinx.browser.document
import kotlinx.browser.window
import kotlinx.coroutines.delay
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Canvas
import org.jetbrains.compose.web.dom.Div
import org.w3c.dom.CanvasRenderingContext2D
import org.w3c.dom.HTMLCanvasElement

// Logo FernanApps (mismo SVG del mockup)
private const val LOGO_SVG = """<svg viewBox="0 0 512 512" width="100%" height="100%">
<path fill="currentColor" d="M345.35,235.91c-21.78-22-30.28-45.59-18.19-77.34,17.08-44.85-4.24-85.93-46.59-97.6C229,46.76,178.91,89.13,189.79,141.86c13.38,64.82,4.65,124.73-24.89,183-10,19.8-21.69,37.3-40.84,49.76-22.5,14.64-30.23,36.7-19.88,55.62,9.71,17.75,24.74,27.23,45.92,22.33,21.39-5,33.3-23.7,31.81-50.55-3.33-59.88,25.82-108.22,57.15-154.84,12.59-18.74,35.16-22.65,56.94-14.72,13.71,5,25.22,12.5,31.39,23.39a72.85,72.85,0,0,1,25.36-13.68A53.47,53.47,0,0,1,345.35,235.91ZM164.64,415c-4.7,15.56-17.87,22.65-33.7,17.5-14.85-4.83-20.17-17.82-15.63-32.11,4.62-14.55,15.73-21.13,31.65-16.18C162.24,389.08,169,400.49,164.64,415Zm145.2-282.28c-7.27,30.94-25.52,43.56-53.55,37-29.91-7-46.57-31.58-39.94-59,6-25,32.72-41.33,57.94-35.49A47.79,47.79,0,0,1,309.85,132.75Z"/>
<path fill="currentColor" d="M409.65,287.63c-1.5-11.83-6.76-21.93-15.2-28.23a34,34,0,0,0-7.66-4.28c-1.17-.36-2.38-.68-3.63-1q-3.24-.72-6.39-1.55c-6.65-.72-27.45-1.13-44.74,18.22A71,71,0,0,0,324.5,281a25.08,25.08,0,0,1-2.38,3.23c-4.62,5.25-11.54,9.08-19.43,11.15a54.76,54.76,0,0,1-31.45-1.2c-12.42-4.34-25.92.12-30.51,10.1-4.71,10.26-.81,24.76,8.14,30.22,10.19,6.21,23.25,3.61,31.55-6.33,9.32-11.16,17.9-17.46,26.92-19,10.72-1.85,22.07,3,36,14.44.9.74,1.85,1.42,2.8,2.09a42,42,0,0,0,43.45,2.25C404.12,319.82,411.77,304.46,409.65,287.63ZM260,325.09a12.73,12.73,0,1,1,12.73-12.73A12.73,12.73,0,0,1,260,325.09Zm103.28-7.68a26.25,26.25,0,0,1-.65-49.21c.52-.19,1-.38,1.59-.54a26.25,26.25,0,1,1-.94,49.75Z"/>
</svg>"""

@Composable
fun SplashScreen() {
    val palette = ColorMode.current.toSitePalette()
    var visible by remember { mutableStateOf(true) }
    var fading by remember { mutableStateOf(false) }
    var logoOn by remember { mutableStateOf(false) }
    var textOn by remember { mutableStateOf(false) }

    if (!visible) return

    LaunchedEffect(Unit) {
        // Patrón de parpadeo del logo (logoBlink 1.4s del mockup)
        delay(210); logoOn = true
        delay(280); logoOn = false
        delay(280); logoOn = true
        delay(140); logoOn = false
        delay(140); logoOn = true
        delay(450); textOn = true
        delay(1500); fading = true
        delay(500); visible = false
    }

    Div(
        Modifier
            .position(Position.Fixed)
            .top(0.px)
            .left(0.px)
            .width(100.vw)
            .height(100.vh)
            .backgroundColor(palette.bg)
            .zIndex(9999)
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .justifyContent(JustifyContent.Center)
            .opacity(if (fading) 0 else 1)
            .transition(Transition.of("opacity", 0.5.s, AnimationTimingFunction.EaseOut))
            .styleModifier { if (fading) property("pointer-events", "none") }
            .toAttrs { id("splash") }
    ) {
        SplashCanvas()

        Div(
            Modifier
                .position(Position.Relative)
                .zIndex(1)
                .display(DisplayStyle.Flex)
                .flexDirection(FlexDirection.Column)
                .alignItems(AlignItems.Center)
                .gap(24.px)
                .toAttrs()
        ) {
            Div(
                Modifier
                    .size(180.px)
                    .color(palette.accent)
                    .opacity(if (logoOn) 1 else 0)
                    .toAttrs {
                        ref { el ->
                            el.innerHTML = LOGO_SVG
                            onDispose { }
                        }
                    }
            )
            Div(
                Modifier
                    .display(DisplayStyle.Flex)
                    .flexDirection(FlexDirection.Column)
                    .alignItems(AlignItems.Center)
                    .gap(4.px)
                    .opacity(if (textOn) 1 else 0)
                    .transition(Transition.of("opacity", 0.3.s, AnimationTimingFunction.EaseOut))
                    .toAttrs()
            ) {
                SpanText(
                    SiteContent.profile.splashTop,
                    Modifier
                        .fontFamily(Typography.display, "sans-serif")
                        .fontSize(1.cssRem)
                        .letterSpacing(8.px)
                        .color(palette.textSecondary)
                )
                SpanText(
                    SiteContent.profile.splashBottom,
                    Modifier
                        .fontFamily(Typography.display, "sans-serif")
                        .fontSize(2.2.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .letterSpacing(14.px)
                        .color(palette.accent)
                )
            }
        }
    }
}

@Composable
private fun SplashCanvas() {
    Canvas(
        Modifier
            .position(Position.Absolute)
            .top(0.px)
            .left(0.px)
            .width(100.percent)
            .height(100.percent)
            .toAttrs { id("splash-canvas") }
    )

    LaunchedEffect(Unit) {
        val canvas = document.getElementById("splash-canvas") as? HTMLCanvasElement ?: return@LaunchedEffect
        val ctx = canvas.getContext("2d") as? CanvasRenderingContext2D ?: return@LaunchedEffect

        val base = Colors.CanvasRgb.splashBase
        val grid = 100
        var w = 0.0
        var h = 0.0
        var t = 0.0

        data class N(val ox: Double, val oy: Double, var x: Double, var y: Double)
        val nodes = mutableListOf<N>()

        fun resize() {
            w = window.innerWidth.toDouble()
            h = window.innerHeight.toDouble()
            canvas.width = w.toInt()
            canvas.height = h.toInt()
            nodes.clear()
            val cols = (w / grid).toInt() + 2
            val rows = (h / grid).toInt() + 2
            val ox = (w - (cols - 1) * grid) / 2
            val oy = (h - (rows - 1) * grid) / 2
            for (r in 0 until rows) {
                for (c in 0 until cols) {
                    val x = ox + c * grid
                    val y = oy + r * grid
                    nodes.add(N(x, y, x, y))
                }
            }
        }

        fun frame() {
            // El splash se desmonta del DOM al terminar; ahi se detiene la animacion
            if (!canvas.isConnected) return
            t += 0.012
            ctx.clearRect(0.0, 0.0, w, h)

            val cols = (w / grid).toInt() + 2
            val rows = (h / grid).toInt() + 2

            for (n in nodes) {
                n.x = n.ox + kotlin.math.sin(n.ox * 0.01 + t) * 6
                n.y = n.oy + kotlin.math.cos(n.oy * 0.01 + t * 0.8) * 5
            }

            ctx.lineWidth = 1.0
            ctx.strokeStyle = "rgba(${base[0]},${base[1]},${base[2]},0.08)"
            for (i in nodes.indices) {
                val n = nodes[i]
                val c = i % cols
                val r = i / cols
                if (c < cols - 1 && i + 1 < nodes.size) {
                    ctx.beginPath()
                    ctx.moveTo(n.x, n.y)
                    ctx.lineTo(nodes[i + 1].x, nodes[i + 1].y)
                    ctx.stroke()
                }
                if (r < rows - 1 && i + cols < nodes.size) {
                    ctx.beginPath()
                    ctx.moveTo(n.x, n.y)
                    ctx.lineTo(nodes[i + cols].x, nodes[i + cols].y)
                    ctx.stroke()
                }
            }

            ctx.fillStyle = "rgba(${base[0]},${base[1]},${base[2]},0.15)"
            for (n in nodes) {
                ctx.beginPath()
                ctx.arc(n.x, n.y, 1.5, 0.0, kotlin.math.PI * 2)
                ctx.fill()
            }

            window.requestAnimationFrame { frame() }
        }

        resize()
        frame()
    }
}
