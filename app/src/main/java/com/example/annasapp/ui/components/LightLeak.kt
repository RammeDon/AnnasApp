package com.example.annasapp.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

/**
 * Slow-drifting warm radial that traverses the canvas on a very long cycle.
 * Each instance picks an independent X/Y phase so two leaks layered on a
 * screen never re-sync. Used by [AppBackground] and the love-letter chapter.
 */
@Composable
fun LightLeak(
    color: Color,
    modifier: Modifier = Modifier,
    alpha: Float = 0.18f,
    radiusFraction: Float = 0.55f,
    cycleMillisX: Int = 41_000,
    cycleMillisY: Int = 53_000,
    phaseSeed: Int = 0,
    label: String = "light-leak"
) {
    val transition = rememberInfiniteTransition(label = label)
    val baseStartX = ((phaseSeed * 0.317f) % 1f).let { if (it < 0f) it + 1f else it }
    val baseStartY = ((phaseSeed * 0.581f + 0.13f) % 1f).let { if (it < 0f) it + 1f else it }

    val driftX by transition.animateFloat(
        initialValue = baseStartX * 0.7f - 0.2f,
        targetValue  = 1f - baseStartX * 0.7f + 0.2f,
        animationSpec = infiniteRepeatable(
            animation  = tween(cycleMillisX),
            repeatMode = RepeatMode.Reverse
        ),
        label = "$label-x"
    )
    val driftY by transition.animateFloat(
        initialValue = baseStartY * 0.6f - 0.1f,
        targetValue  = 1f - baseStartY * 0.6f + 0.1f,
        animationSpec = infiniteRepeatable(
            animation  = tween(cycleMillisY),
            repeatMode = RepeatMode.Reverse
        ),
        label = "$label-y"
    )

    Canvas(modifier = modifier) {
        val r = size.minDimension * radiusFraction
        val center = Offset(size.width * driftX, size.height * driftY)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    color.copy(alpha = alpha),
                    color.copy(alpha = alpha * 0.45f),
                    color.copy(alpha = 0f)
                ),
                center = center,
                radius = r
            ),
            radius = r,
            center = center
        )
    }
}
