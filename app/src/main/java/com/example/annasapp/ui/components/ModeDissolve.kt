package com.example.annasapp.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import com.example.annasapp.ui.motion.Easings

/**
 * Radial wipe transition for mode toggle. Replaces the original black/white
 * flash with a soft, palette-true radial dissolve from a focal origin
 * (defaults to the top-right where the toggle pill sits). Blocks input
 * while the wipe is in flight.
 */
@Composable
fun ModeDissolve(
    active: Boolean,
    goingDark: Boolean,
    modifier: Modifier = Modifier,
    durationMillis: Int = 360,
    originX: Float = 0.92f,
    originY: Float = 0.10f
) {
    val progress by animateFloatAsState(
        targetValue   = if (active) 1f else 0f,
        animationSpec = tween(durationMillis = durationMillis, easing = Easings.softInOut),
        label         = "mode-dissolve"
    )

    if (progress <= 0.001f) return

    val washColor = remember(goingDark) {
        if (goingDark) Color(0xFF0B0710) else Color(0xFFFDFAF4)
    }
    val edgeColor = remember(goingDark) {
        if (goingDark) Color(0xFF1A0E1C) else Color(0xFFFFFFFF)
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .pointerInput(active) {
                if (active) {
                    awaitPointerEventScope { while (true) { awaitPointerEvent() } }
                }
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width * originX
            val cy = size.height * originY
            val maxR = Math.hypot(
                maxOf(cx, size.width - cx).toDouble(),
                maxOf(cy, size.height - cy).toDouble()
            ).toFloat() * 1.05f

            // Curve the alpha so the dissolve appears to bloom outward
            // even though the radial gradient itself sweeps with `progress`.
            val r = maxR * progress
            val edgeAlpha = (progress * 1.6f).coerceAtMost(1f)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        washColor.copy(alpha = edgeAlpha),
                        washColor.copy(alpha = edgeAlpha * 0.85f),
                        edgeColor.copy(alpha = (edgeAlpha * 0.4f).coerceAtMost(1f)),
                        Color.Transparent
                    ),
                    center = Offset(cx, cy),
                    radius = r.coerceAtLeast(1f)
                ),
                radius = r.coerceAtLeast(1f),
                center = Offset(cx, cy)
            )
        }
    }
}
