package com.example.annasapp.ui.motion

import androidx.compose.animation.core.Animatable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.graphicsLayer
import kotlinx.coroutines.delay

/**
 * Stagger-reveal modifier: translates from `+offsetY` to 0 and fades in,
 * with a per-index delay. Mount once on first composition.
 */
@Composable
fun Modifier.staggerReveal(
    index: Int,
    delayPerItem: Long = 90L,
    initialOffsetY: Float = 24f
): Modifier {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        delay(index * delayPerItem)
        progress.animateTo(1f, Springs.gentle)
    }
    return this
        .alpha(progress.value)
        .graphicsLayer {
            translationY = (1f - progress.value) * initialOffsetY
        }
}
