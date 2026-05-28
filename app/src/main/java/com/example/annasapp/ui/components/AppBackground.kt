package com.example.annasapp.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import com.example.annasapp.ui.theme.AppPalette

/**
 * Full-bleed layered background:
 *   1) soft vertical wash (top → bottom mode-tinted gradient)
 *   2) a slow-drifting radial bloom of `primarySoft` to give depth
 *   3) an accent warm glow off the lower-right
 *   4) two cinematic light leaks layered over the content (Cornflower: gold,
 *      Goth: candle amber — both very low alpha, very slow cycle)
 *   5) [AmbientLayer] — drifting petals / embers + dust motes per mode
 *
 * Layers 4 and 5 sit *above* the chapter content so ambient drifts gently
 * across photos, story beats, and the letter without per-chapter wiring.
 */
@Composable
fun AppBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val palette = AppPalette.current

    val transition = rememberInfiniteTransition(label = "bg-drift")
    val driftX by transition.animateFloat(
        initialValue  = 0.30f,
        targetValue   = 0.70f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 22000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bg-driftx"
    )
    val driftY by transition.animateFloat(
        initialValue  = 0.20f,
        targetValue   = 0.50f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 27000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bg-drifty"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .drawBehind {
                // Layer 1 — vertical wash
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(palette.backgroundTop, palette.backgroundBottom)
                    )
                )
                // Layer 2 — drifting radial bloom (subtle in light, glowing-ember in goth)
                val center = Offset(size.width * driftX, size.height * driftY)
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            palette.primarySoft.copy(alpha = if (palette.isGoth) 0.18f else 0.28f),
                            palette.primarySoft.copy(alpha = 0f)
                        ),
                        center = center,
                        radius = size.minDimension * 0.85f
                    ),
                    radius = size.minDimension * 0.85f,
                    center = center
                )
                // Layer 3 — accent warm glow off the lower-right (gold leaf / candle)
                val warmCenter = Offset(size.width * (1f - driftX * 0.3f), size.height * (1f - driftY * 0.4f))
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            palette.accentWarm.copy(alpha = if (palette.isGoth) 0.10f else 0.14f),
                            palette.accentWarm.copy(alpha = 0f)
                        ),
                        center = warmCenter,
                        radius = size.minDimension * 0.6f
                    ),
                    radius = size.minDimension * 0.6f,
                    center = warmCenter
                )
            }
    ) {
        content()
        // Two phase-offset light leaks. Goth uses a tighter, warmer single
        // candle wash; Cornflower stacks a soft gold + a faint blush.
        if (palette.isGoth) {
            LightLeak(
                color          = palette.accentWarm,
                alpha          = 0.10f,
                radiusFraction = 0.55f,
                cycleMillisX   = 47_000,
                cycleMillisY   = 61_000,
                phaseSeed      = 1,
                label          = "leak-candle",
                modifier       = Modifier.fillMaxSize()
            )
        } else {
            LightLeak(
                color          = palette.accentWarm,
                alpha          = 0.14f,
                radiusFraction = 0.60f,
                cycleMillisX   = 41_000,
                cycleMillisY   = 53_000,
                phaseSeed      = 1,
                label          = "leak-gold",
                modifier       = Modifier.fillMaxSize()
            )
            LightLeak(
                color          = palette.accentRose,
                alpha          = 0.08f,
                radiusFraction = 0.45f,
                cycleMillisX   = 59_000,
                cycleMillisY   = 67_000,
                phaseSeed      = 7,
                label          = "leak-blush",
                modifier       = Modifier.fillMaxSize()
            )
        }
        AmbientLayer(modifier = Modifier.fillMaxSize())
    }
}
