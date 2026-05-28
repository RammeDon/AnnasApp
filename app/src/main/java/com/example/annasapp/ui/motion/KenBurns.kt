package com.example.annasapp.ui.motion

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import kotlin.math.abs

/**
 * Slow cinematic pan + zoom, deterministic per `randomSeed` so each photo
 * chapter feels unique. Triangle-wave progress so the loop reverses cleanly
 * with no seam.
 */
@Composable
fun Modifier.kenBurns(
    durationMillis: Int = 14_000,
    randomSeed: Int = 0,
    scaleFrom: Float = 1.0f,
    scaleTo: Float = 1.12f,
    panRange: Float = 0.04f
): Modifier {
    val seedNorm = remember(randomSeed) {
        val r1Raw = abs(randomSeed * 16807) % 1000
        val r2Raw = abs(randomSeed * 48271 + 13) % 1000
        val phaseRaw = abs(randomSeed % 997) / 997f
        Triple(
            r1Raw / 1000f - 0.5f,   // -0.5 .. 0.5
            r2Raw / 1000f - 0.5f,
            phaseRaw                // 0 .. 1
        )
    }
    val (rx, ry, phase) = seedNorm

    val transition = rememberInfiniteTransition(label = "kenBurns-$randomSeed")
    val raw by transition.animateFloat(
        initialValue = phase,
        targetValue  = phase + 1f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "kenBurns-progress"
    )

    return graphicsLayer {
        // Triangle wave: 0 → 1 → 0
        val t = ((raw % 1f) + 1f) % 1f
        val tri = if (t < 0.5f) t * 2f else (1f - t) * 2f
        val eased = Easings.softInOut.transform(tri)

        val scale = scaleFrom + (scaleTo - scaleFrom) * eased
        scaleX = scale
        scaleY = scale
        translationX = rx * panRange * size.width * eased
        translationY = ry * panRange * size.height * eased
        transformOrigin = TransformOrigin(0.5f, 0.5f)
    }
}
