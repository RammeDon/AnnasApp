package com.example.annasapp.ui.motion

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.sin
import kotlin.random.Random

/**
 * Generic particle system. One Canvas, one withFrameNanos loop, recycled
 * particles. The drawer is the variation point — Petal, Ember, Firefly,
 * Sparkle, DustMote, Heart.
 */

enum class ParticleDrawer { Petal, Ember, Firefly, Sparkle, DustMote, Heart }

data class ParticleSpec(
    val drawer: ParticleDrawer,
    val colors: List<Color>,
    val maxCount: Int = 25,
    /** Particles spawned per second on average. */
    val spawnRatePerSec: Float = 4f,
    /** Horizontal acceleration applied to velocityX each frame. */
    val windX: Float = 0f,
    /** Vertical acceleration applied to velocityY each frame. */
    val gravityY: Float = 0f,
    val lifetimeMsMin: Long = 6_000L,
    val lifetimeMsMax: Long = 12_000L,
    val sizeDpMin: Float = 8f,
    val sizeDpMax: Float = 16f,
    val alphaMin: Float = 0.40f,
    val alphaMax: Float = 0.85f,
    /** Particles to spawn immediately when the field mounts. */
    val initialBurst: Int = 0,
    /** Y origin range (0..1 of canvas); e.g. 1.05..1.10 for "start below". */
    val originYMin: Float = 1.02f,
    val originYMax: Float = 1.10f,
    val originXMin: Float = -0.05f,
    val originXMax: Float = 1.05f,
    /** Velocity in fraction-of-canvas-per-second. */
    val velocityYMin: Float = -0.06f,
    val velocityYMax: Float = -0.02f,
    val velocityXMin: Float = -0.02f,
    val velocityXMax: Float = 0.02f,
    /** Rotation rate in degrees per second. */
    val rotationSpeedMin: Float = -30f,
    val rotationSpeedMax: Float = 30f
)

internal class Particle {
    var x: Float = 0f
    var y: Float = 0f
    var vx: Float = 0f
    var vy: Float = 0f
    var rotation: Float = 0f
    var rotationSpeed: Float = 0f
    var sizeDp: Float = 12f
    var alpha: Float = 0.6f
    var color: Color = Color.White
    var ageMs: Long = 0L
    var lifetimeMs: Long = 8_000L
    var seed: Float = 0f
    var alive: Boolean = false
}

private fun spawn(p: Particle, spec: ParticleSpec, rng: Random) {
    p.x = lerp(spec.originXMin, spec.originXMax, rng.nextFloat())
    p.y = lerp(spec.originYMin, spec.originYMax, rng.nextFloat())
    p.vx = lerp(spec.velocityXMin, spec.velocityXMax, rng.nextFloat())
    p.vy = lerp(spec.velocityYMin, spec.velocityYMax, rng.nextFloat())
    p.rotation = rng.nextFloat() * 360f
    p.rotationSpeed = lerp(spec.rotationSpeedMin, spec.rotationSpeedMax, rng.nextFloat())
    p.sizeDp = lerp(spec.sizeDpMin, spec.sizeDpMax, rng.nextFloat())
    p.alpha = lerp(spec.alphaMin, spec.alphaMax, rng.nextFloat())
    p.color = if (spec.colors.isEmpty()) Color.White else spec.colors[rng.nextInt(spec.colors.size)]
    p.ageMs = 0L
    p.lifetimeMs = lerp(spec.lifetimeMsMin.toFloat(), spec.lifetimeMsMax.toFloat(), rng.nextFloat()).toLong()
    p.seed = rng.nextFloat()
    p.alive = true
}

private fun update(p: Particle, spec: ParticleSpec, dtMs: Float) {
    val dtSec = dtMs / 1000f
    p.vx += spec.windX * dtSec
    p.vy += spec.gravityY * dtSec
    p.x += p.vx * dtSec
    p.y += p.vy * dtSec
    p.rotation += p.rotationSpeed * dtSec
    p.ageMs += dtMs.toLong()
    if (p.ageMs > p.lifetimeMs || p.y < -0.20f || p.y > 1.20f || p.x < -0.20f || p.x > 1.20f) {
        p.alive = false
    }
}

private fun lifeAlpha(p: Particle): Float {
    val t = p.ageMs.toFloat() / p.lifetimeMs.toFloat()
    val fadeIn = (t / 0.20f).coerceAtMost(1f)
    val fadeOut = ((1f - t) / 0.30f).coerceAtMost(1f).coerceAtLeast(0f)
    return p.alpha * fadeIn * fadeOut
}

@Composable
fun ParticleField(
    spec: ParticleSpec,
    modifier: Modifier = Modifier
) {
    val particles = remember(spec.maxCount) { Array(max(1, spec.maxCount)) { Particle() } }
    val rng = remember { Random(System.nanoTime()) }
    var frameTime by remember { mutableLongStateOf(0L) }

    LaunchedEffect(spec) {
        var lastNs = 0L
        var spawnAccum = 0f
        // Initial burst.
        var bursts = spec.initialBurst.coerceAtMost(particles.size)
        var i = 0
        while (bursts > 0 && i < particles.size) {
            if (!particles[i].alive) {
                spawn(particles[i], spec, rng)
                bursts--
            }
            i++
        }
        while (true) {
            androidx.compose.runtime.withFrameNanos { nowNs ->
                val dtMs = if (lastNs == 0L) 16f else ((nowNs - lastNs) / 1_000_000f).coerceAtMost(50f)
                lastNs = nowNs
                for (p in particles) if (p.alive) update(p, spec, dtMs)
                spawnAccum += spec.spawnRatePerSec * dtMs / 1000f
                while (spawnAccum >= 1f) {
                    spawnAccum -= 1f
                    val slot = particles.indexOfFirst { !it.alive }
                    if (slot < 0) break
                    spawn(particles[slot], spec, rng)
                }
                frameTime = nowNs
            }
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        frameTime // subscribe to per-frame state
        for (p in particles) {
            if (!p.alive) continue
            val cx = p.x * size.width
            val cy = p.y * size.height
            val sizePx = p.sizeDp.dp.toPx()
            val a = lifeAlpha(p).coerceIn(0f, 1f)
            when (spec.drawer) {
                ParticleDrawer.Petal    -> drawPetal(cx, cy, sizePx, p.rotation, p.color, a)
                ParticleDrawer.Ember    -> drawEmber(cx, cy, sizePx, p.color, a)
                ParticleDrawer.Firefly  -> drawFirefly(cx, cy, sizePx, p.seed, p.ageMs, p.color, a)
                ParticleDrawer.Sparkle  -> drawSparkle(cx, cy, sizePx, p.rotation, p.color, a)
                ParticleDrawer.DustMote -> drawDustMote(cx, cy, sizePx, p.color, a)
                ParticleDrawer.Heart    -> drawHeart(cx, cy, sizePx, p.rotation, p.color, a)
            }
        }
    }
}

/* -------------------------------------------------------------------------- */
/*  Drawers                                                                   */
/* -------------------------------------------------------------------------- */

private fun DrawScope.drawPetal(
    cx: Float, cy: Float, sizePx: Float, rotation: Float, color: Color, alpha: Float
) {
    rotate(rotation, Offset(cx, cy)) {
        val w = sizePx * 0.6f
        val h = sizePx
        val path = Path().apply {
            moveTo(cx, cy - h * 0.5f)
            cubicTo(
                cx + w, cy - h * 0.3f,
                cx + w, cy + h * 0.3f,
                cx, cy + h * 0.5f
            )
            cubicTo(
                cx - w, cy + h * 0.3f,
                cx - w, cy - h * 0.3f,
                cx, cy - h * 0.5f
            )
            close()
        }
        drawPath(path = path, color = color.copy(alpha = alpha))
        // tiny midrib for definition
        drawLine(
            color  = color.copy(alpha = alpha * 0.35f),
            start  = Offset(cx, cy - h * 0.42f),
            end    = Offset(cx, cy + h * 0.42f),
            strokeWidth = 0.6.dp.toPx()
        )
    }
}

private fun DrawScope.drawEmber(
    cx: Float, cy: Float, sizePx: Float, color: Color, alpha: Float
) {
    val r = sizePx * 0.55f
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                color.copy(alpha = alpha),
                color.copy(alpha = alpha * 0.5f),
                color.copy(alpha = 0f)
            ),
            center = Offset(cx, cy),
            radius = r * 2.2f
        ),
        radius = r * 2.2f,
        center = Offset(cx, cy)
    )
    // hot core
    drawCircle(
        color  = color.copy(alpha = alpha.coerceAtMost(0.95f)),
        radius = r * 0.40f,
        center = Offset(cx, cy)
    )
}

private fun DrawScope.drawFirefly(
    cx: Float, cy: Float, sizePx: Float, seed: Float, ageMs: Long, color: Color, alpha: Float
) {
    val phase = seed * 6.2831853f
    val pulse = 0.55f + 0.45f * sin(phase + ageMs / 380f)
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                color.copy(alpha = alpha * pulse),
                color.copy(alpha = 0f)
            ),
            center = Offset(cx, cy),
            radius = sizePx * 1.6f
        ),
        radius = sizePx * 1.6f,
        center = Offset(cx, cy)
    )
    drawCircle(
        color  = color.copy(alpha = alpha * pulse),
        radius = sizePx * 0.30f,
        center = Offset(cx, cy)
    )
}

private fun DrawScope.drawSparkle(
    cx: Float, cy: Float, sizePx: Float, rotation: Float, color: Color, alpha: Float
) {
    rotate(rotation, Offset(cx, cy)) {
        val arm = sizePx * 0.55f
        val stroke = (sizePx * 0.10f).coerceAtLeast(1.dp.toPx())
        drawLine(
            color  = color.copy(alpha = alpha),
            start  = Offset(cx - arm, cy),
            end    = Offset(cx + arm, cy),
            strokeWidth = stroke
        )
        drawLine(
            color  = color.copy(alpha = alpha),
            start  = Offset(cx, cy - arm),
            end    = Offset(cx, cy + arm),
            strokeWidth = stroke
        )
        // tiny diagonal accents
        val diag = arm * 0.5f
        drawLine(
            color  = color.copy(alpha = alpha * 0.6f),
            start  = Offset(cx - diag, cy - diag),
            end    = Offset(cx + diag, cy + diag),
            strokeWidth = stroke * 0.7f
        )
        drawLine(
            color  = color.copy(alpha = alpha * 0.6f),
            start  = Offset(cx - diag, cy + diag),
            end    = Offset(cx + diag, cy - diag),
            strokeWidth = stroke * 0.7f
        )
    }
}

private fun DrawScope.drawDustMote(
    cx: Float, cy: Float, sizePx: Float, color: Color, alpha: Float
) {
    drawCircle(
        color  = color.copy(alpha = alpha * 0.55f),
        radius = sizePx * 0.18f,
        center = Offset(cx, cy)
    )
}

private fun DrawScope.drawHeart(
    cx: Float, cy: Float, sizePx: Float, rotation: Float, color: Color, alpha: Float
) {
    rotate(rotation, Offset(cx, cy)) {
        val s = sizePx * 0.8f
        val path = Path().apply {
            moveTo(cx, cy + s * 0.45f)
            cubicTo(
                cx - s * 0.95f, cy + s * 0.05f,
                cx - s * 0.55f, cy - s * 0.55f,
                cx, cy - s * 0.18f
            )
            cubicTo(
                cx + s * 0.55f, cy - s * 0.55f,
                cx + s * 0.95f, cy + s * 0.05f,
                cx, cy + s * 0.45f
            )
            close()
        }
        drawPath(path = path, color = color.copy(alpha = alpha))
        drawPath(
            path = path,
            color = color.copy(alpha = alpha * 0.8f),
            style = Stroke(width = 1.dp.toPx())
        )
    }
}

/* -------------------------------------------------------------------------- */
/*  Helpers                                                                   */
/* -------------------------------------------------------------------------- */

private fun lerp(a: Float, b: Float, t: Float): Float = a + (b - a) * t

/**
 * A pre-built one-shot burst: spawn N particles immediately at a given origin,
 * radiating outward. Used by easter-egg taps. The field tears down when the
 * caller removes it from composition.
 */
fun radialBurstSpec(
    drawer: ParticleDrawer,
    colors: List<Color>,
    count: Int = 18,
    sizeRange: ClosedFloatingPointRange<Float> = 8f..14f,
    speed: Float = 0.6f,
    lifetimeMs: Long = 1400L
): ParticleSpec {
    // Velocities in fraction-of-canvas-per-second; speed sets the average.
    return ParticleSpec(
        drawer            = drawer,
        colors            = colors,
        maxCount          = count,
        spawnRatePerSec   = 0f,
        initialBurst      = count,
        originXMin        = 0.48f, originXMax = 0.52f,
        originYMin        = 0.48f, originYMax = 0.52f,
        velocityXMin      = -speed, velocityXMax = speed,
        velocityYMin      = -speed, velocityYMax = speed,
        rotationSpeedMin  = -180f, rotationSpeedMax = 180f,
        sizeDpMin         = sizeRange.start, sizeDpMax = sizeRange.endInclusive,
        alphaMin          = 0.7f, alphaMax = 0.95f,
        lifetimeMsMin     = lifetimeMs, lifetimeMsMax = lifetimeMs + 400L,
        gravityY          = 0.4f
    )
}

/**
 * Mount a [ParticleField] for the duration of one burst, then call [onDone].
 * Use to spawn easter-egg / confirmation effects from a keyed gate.
 */
@Composable
fun OneShotBurst(spec: ParticleSpec, onDone: () -> Unit) {
    androidx.compose.runtime.LaunchedEffect(spec) {
        kotlinx.coroutines.delay(spec.lifetimeMsMax + 400L)
        onDone()
    }
    ParticleField(spec = spec, modifier = androidx.compose.ui.Modifier.fillMaxSize())
}

/**
 * Spec for a top-down petal/ember "shower" — drops from above the screen
 * with high density for a short window. Used by easter-egg taps.
 */
fun petalShowerSpec(
    drawer: ParticleDrawer,
    colors: List<Color>,
    count: Int = 90,
    lifetimeMs: Long = 2_400L
): ParticleSpec = ParticleSpec(
    drawer            = drawer,
    colors            = colors,
    maxCount          = count,
    spawnRatePerSec   = 0f,
    initialBurst      = count,
    originXMin        = -0.05f, originXMax = 1.05f,
    originYMin        = -0.30f, originYMax = -0.05f,
    velocityYMin      = 0.20f, velocityYMax = 0.55f,
    velocityXMin      = -0.10f, velocityXMax = 0.10f,
    windX             = 0f,
    gravityY          = 0.15f,
    rotationSpeedMin  = -180f, rotationSpeedMax = 180f,
    sizeDpMin         = 9f, sizeDpMax = 16f,
    alphaMin          = 0.65f, alphaMax = 0.95f,
    lifetimeMsMin     = lifetimeMs, lifetimeMsMax = lifetimeMs + 400L
)

@Suppress("unused")
private fun unitCircle(theta: Float) = Offset(cos(theta), sin(theta))
