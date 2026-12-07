package dev.fernanapps.components.common

import dev.fernanapps.theme.Colors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import kotlinx.browser.document
import kotlinx.browser.window
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Canvas
import org.w3c.dom.CanvasRenderingContext2D
import org.w3c.dom.HTMLCanvasElement
import kotlin.random.Random

private fun path2D(d: String): dynamic = js("new Path2D(d)")

// Paths de Simple Icons usados por el icono flotante del mockup
private val FLOATING_ICON_PATHS = listOf(
    // Kotlin
    "M24 24H0V0h24L12 12Z",
    // Android
    "M18.4395 5.5586c-.675 1.1664-1.352 2.3318-2.0274 3.498-.0366-.0155-.0742-.0286-.1113-.043-1.8249-.6957-3.484-.8-4.42-.787-1.8551.0185-3.3544.4643-4.2597.8203-.084-.1494-1.7526-3.021-2.0215-3.4864a1.1451 1.1451 0 0 0-.1406-.1914c-.3312-.364-.9054-.4859-1.379-.203-.475.282-.7136.9361-.3886 1.5019 1.9466 3.3696-.0966-.2158 1.9473 3.3593.0172.031-.4946.2642-1.3926 1.0177C2.8987 12.176.452 14.772 0 18.9902h24c-.119-1.1108-.3686-2.099-.7461-3.0683-.7438-1.9118-1.8435-3.2928-2.7402-4.1836a12.1048 12.1048 0 0 0-2.1309-1.6875c.6594-1.122 1.312-2.2559 1.9649-3.3848.2077-.3615.1886-.7956-.0079-1.1191a1.1001 1.1001 0 0 0-.8515-.5332c-.5225-.0536-.9392.3128-1.0488.5449zm-.0391 8.461c.3944.5926.324 1.3306-.1563 1.6503-.4799.3197-1.188.0985-1.582-.4941-.3944-.5927-.324-1.3307.1563-1.6504.4727-.315 1.1812-.1086 1.582.4941zM7.207 13.5273c.4803.3197.5506 1.0577.1563 1.6504-.394.5926-1.1038.8138-1.584.4941-.48-.3197-.5503-1.0577-.1563-1.6504.4008-.6021 1.1087-.8106 1.584-.4941z",
    // Flutter
    "M14.314 0L2.3 12 6 15.7 21.684.013h-7.357zm.014 11.072L7.857 17.53l6.47 6.47H21.7l-6.46-6.468 6.46-6.46h-7.37z",
    // .NET
    "M24 8.77h-2.468v7.565h-1.425V8.77h-2.462V7.53H24zm-6.852 7.565h-4.821V7.53h4.63v1.24h-3.205v2.494h2.953v1.234h-2.953v2.604h3.396zm-6.708 0H8.882L4.78 9.863a2.896 2.896 0 0 1-.258-.51h-.036c.032.189.048.592.048 1.21v5.772H3.157V7.53h1.659l3.965 6.32c.167.261.275.442.323.54h.024c-.04-.233-.06-.629-.06-1.185V7.529h1.372zm-8.703-.693a.868.829 0 0 1-.869.829.868.829 0 0 1-.868-.83.868.829 0 0 1 .868-.828.868.829 0 0 1 .869.829Z",
    // TypeScript
    "M1.125 0C.502 0 0 .502 0 1.125v21.75C0 23.498.502 24 1.125 24h21.75c.623 0 1.125-.502 1.125-1.125V1.125C24 .502 23.498 0 22.875 0zm17.363 9.75c.612 0 1.154.037 1.627.111a6.38 6.38 0 0 1 1.306.34v2.458a3.95 3.95 0 0 0-.643-.361 5.093 5.093 0 0 0-.717-.26 5.453 5.453 0 0 0-1.426-.2c-.3 0-.573.028-.819.086a2.1 2.1 0 0 0-.623.242c-.17.104-.3.229-.393.374a.888.888 0 0 0-.14.49c0 .196.053.373.156.529.104.156.252.304.443.444s.423.276.696.41c.273.135.582.274.926.416.47.197.892.407 1.266.628.374.222.695.473.963.753.268.279.472.598.614.957.142.359.214.776.214 1.253 0 .657-.125 1.21-.373 1.656a3.033 3.033 0 0 1-1.012 1.085 4.38 4.38 0 0 1-1.487.596c-.566.12-1.163.18-1.79.18a9.916 9.916 0 0 1-1.84-.164 5.544 5.544 0 0 1-1.512-.493v-2.63a5.033 5.033 0 0 0 3.237 1.2c.333 0 .624-.03.872-.09.249-.06.456-.144.623-.25.166-.108.29-.234.373-.38a1.023 1.023 0 0 0-.074-1.089 2.12 2.12 0 0 0-.537-.5 5.597 5.597 0 0 0-.807-.444 27.72 27.72 0 0 0-1.007-.436c-.918-.383-1.602-.852-2.053-1.405-.45-.553-.676-1.222-.676-2.005 0-.614.123-1.141.369-1.582.246-.441.58-.804 1.004-1.089a4.494 4.494 0 0 1 1.47-.629 7.536 7.536 0 0 1 1.77-.201zm-15.113.188h9.563v2.166H9.506v9.646H6.789v-9.646H3.375z",
    // Terminal
    "M22 3H2a2 2 0 00-2 2v14a2 2 0 002 2h20a2 2 0 002-2V5a2 2 0 00-2-2zM8.293 14.707l-3-3a1 1 0 010-1.414l3-3a1 1 0 011.414 1.414L7.414 11l2.293 2.293a1 1 0 01-1.414 1.414zM14 16h-4a1 1 0 010-2h4a1 1 0 010 2z"
)

private class Particle(
    var x: Double,
    var y: Double,
    var vx: Double,
    var vy: Double,
    var life: Double,
    val size: Double
)

@Composable
fun NeuralCanvas() {
    Canvas(
        Modifier
            .position(Position.Fixed)
            .top(0.px)
            .left(0.px)
            .width(100.vw)
            .height(100.vh)
            .zIndex(-1)
            .opacity(0.7f)
            .styleModifier {
                property("mask-image", "radial-gradient(ellipse 85% 80% at 50% 45%, #000 25%, transparent 88%)")
                property("-webkit-mask-image", "radial-gradient(ellipse 85% 80% at 50% 45%, #000 25%, transparent 88%)")
            }
            .toAttrs {
                id("neural-canvas")
            }
    )

    LaunchedEffect(Unit) {
        val canvas = document.getElementById("neural-canvas") as? HTMLCanvasElement ?: return@LaunchedEffect
        val ctx = canvas.getContext("2d") as? CanvasRenderingContext2D ?: return@LaunchedEffect

        val accent = Colors.CanvasRgb.accent
        val base = Colors.CanvasRgb.base
        val grid = 110
        val radius = 300.0
        val push = 40.0

        var w = 0.0
        var h = 0.0
        var t = 0.0

        data class N(val ox: Double, val oy: Double, var x: Double, var y: Double, var e: Double = 0.0)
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

        fun lerp(a: Double, b: Double, f: Double) = a + (b - a) * f

        // Icono flotante con particulas (igual que el mockup)
        val techIcons = FLOATING_ICON_PATHS.map { path2D(it) }
        var currentIcon = 0
        var lastIcon = -1
        var iconTimer = 0.0
        val particles = mutableListOf<Particle>()

        fun nextRandomIcon(): Int {
            var next: Int
            do {
                next = Random.nextInt(techIcons.size)
            } while (next == lastIcon && techIcons.size > 1)
            lastIcon = next
            return next
        }

        fun triggerExplosion(x: Double, y: Double) {
            particles.clear()
            for (i in 0 until 8) {
                val angle = (kotlin.math.PI * 2 / 8) * i + Random.nextDouble() * 0.3
                particles.add(
                    Particle(
                        x = x,
                        y = y,
                        vx = kotlin.math.cos(angle) * (2 + Random.nextDouble() * 2),
                        vy = kotlin.math.sin(angle) * (2 + Random.nextDouble() * 2),
                        life = 1.0,
                        size = 2 + Random.nextDouble() * 2
                    )
                )
            }
        }

        fun updateAndDrawParticles() {
            for (p in particles) {
                p.x += p.vx
                p.y += p.vy
                p.life -= 0.03
                p.vx *= 0.96
                p.vy *= 0.96
            }
            particles.removeAll { it.life <= 0 }
            for (p in particles) {
                val alpha = p.life * 0.5
                ctx.fillStyle = "rgba(${accent[0]},${accent[1]},${accent[2]},$alpha)"
                ctx.beginPath()
                ctx.arc(p.x, p.y, p.size * p.life, 0.0, kotlin.math.PI * 2)
                ctx.fill()
            }
        }

        fun drawFloatingIcon(x: Double, y: Double) {
            val size = 32.0
            val bobble = kotlin.math.sin(t * 2.5) * 4

            // Cambiar icono cada ~6 segundos con explosion
            iconTimer += 0.016
            if (iconTimer > 6) {
                iconTimer = 0.0
                triggerExplosion(x, y + bobble)
                currentIcon = nextRandomIcon()
            }

            updateAndDrawParticles()

            val explodePhase = iconTimer < 0.3 && particles.isNotEmpty()
            val iconAlpha = if (explodePhase) 0.0 else 0.25 + kotlin.math.sin(t * 1.8) * 0.08

            if (iconAlpha > 0) {
                ctx.save()
                ctx.translate(x - size / 2, y - size / 2 + bobble)
                ctx.scale(size / 24, size / 24)
                ctx.fillStyle = "rgba(${accent[0]},${accent[1]},${accent[2]},$iconAlpha)"
                ctx.asDynamic().fill(techIcons[currentIcon])
                ctx.restore()
            }
        }

        fun frame() {
            t += 0.016
            ctx.clearRect(0.0, 0.0, w, h)

            val cols = (w / grid).toInt() + 2
            val ghosts = listOf(
                Pair(w * 0.5 + kotlin.math.sin(t * 0.4) * w * 0.35, h * 0.5 + kotlin.math.cos(t * 0.35) * h * 0.3),
                Pair(w * 0.5 + kotlin.math.cos(t * 0.3 + 2) * w * 0.28, h * 0.5 + kotlin.math.sin(t * 0.38 + 1) * h * 0.32),
                Pair(w * 0.5 + kotlin.math.sin(t * 0.28 + 4) * w * 0.32, h * 0.5 + kotlin.math.cos(t * 0.22 + 3) * h * 0.28)
            )

            for (n in nodes) {
                val wx = kotlin.math.sin(n.ox * 0.01 + t * 0.8) * 5
                val wy = kotlin.math.cos(n.oy * 0.01 + t * 0.7) * 4
                var tx = n.ox + wx
                var ty = n.oy + wy
                var energy = 0.0

                for ((gx, gy) in ghosts) {
                    val dx = tx - gx
                    val dy = ty - gy
                    val d = kotlin.math.sqrt(dx * dx + dy * dy)
                    if (d < radius) {
                        val force = (1 - d / radius) * push
                        val ang = kotlin.math.atan2(dy, dx)
                        tx += kotlin.math.cos(ang) * force
                        ty += kotlin.math.sin(ang) * force
                        energy = maxOf(energy, 1 - d / radius)
                    }
                }
                n.x = lerp(n.x, tx, 0.15)
                n.y = lerp(n.y, ty, 0.15)
                n.e = lerp(n.e, energy, 0.12)
            }

            // Lines
            ctx.lineWidth = 1.0
            for (i in nodes.indices) {
                val n = nodes[i]
                val c = i % cols
                if (c < cols - 1 && i + 1 < nodes.size) {
                    val n2 = nodes[i + 1]
                    val e = (n.e + n2.e) / 2
                    val cr = lerp(base[0].toDouble(), accent[0].toDouble(), e).toInt()
                    val cg = lerp(base[1].toDouble(), accent[1].toDouble(), e).toInt()
                    val cb = lerp(base[2].toDouble(), accent[2].toDouble(), e).toInt()
                    ctx.strokeStyle = "rgba($cr,$cg,$cb,${0.04 + e * 0.16})"
                    ctx.beginPath()
                    ctx.moveTo(n.x, n.y)
                    ctx.lineTo(n2.x, n2.y)
                    ctx.stroke()
                }
                if (i + cols < nodes.size) {
                    val n2 = nodes[i + cols]
                    val e = (n.e + n2.e) / 2
                    val cr = lerp(base[0].toDouble(), accent[0].toDouble(), e).toInt()
                    val cg = lerp(base[1].toDouble(), accent[1].toDouble(), e).toInt()
                    val cb = lerp(base[2].toDouble(), accent[2].toDouble(), e).toInt()
                    ctx.strokeStyle = "rgba($cr,$cg,$cb,${0.04 + e * 0.16})"
                    ctx.beginPath()
                    ctx.moveTo(n.x, n.y)
                    ctx.lineTo(n2.x, n2.y)
                    ctx.stroke()
                }
            }

            // Nodes
            for (n in nodes) {
                val cr = lerp(base[0].toDouble(), accent[0].toDouble(), n.e).toInt()
                val cg = lerp(base[1].toDouble(), accent[1].toDouble(), n.e).toInt()
                val cb = lerp(base[2].toDouble(), accent[2].toDouble(), n.e).toInt()
                ctx.fillStyle = "rgba($cr,$cg,$cb,${0.15 + n.e * 0.3})"
                ctx.beginPath()
                ctx.arc(n.x, n.y, 1.5 + n.e * 3, 0.0, kotlin.math.PI * 2)
                ctx.fill()
            }

            // Icono tech flotante siguiendo al primer cursor fantasma
            drawFloatingIcon(ghosts[0].first, ghosts[0].second)

            window.requestAnimationFrame { frame() }
        }

        window.addEventListener("resize", { resize() })
        resize()
        frame()
    }
}
