package com.example.annasapp.ui.motion

import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.ScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest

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

/**
 * Reveal as the element enters the viewport during a scroll. Triggered once
 * — once revealed, the element stays visible. `triggerOffsetDp` is the
 * distance above the bottom edge at which reveal fires (larger = earlier).
 */
@Composable
fun Modifier.scrollReveal(
    scrollState: ScrollState,
    triggerOffsetDp: Int = 80,
    initialOffsetY: Float = 28f,
    extraDelayMs: Long = 0L
): Modifier {
    val density = LocalDensity.current
    val viewportHeightPx = with(density) { LocalConfiguration.current.screenHeightDp.dp.toPx() }
    val triggerPx = with(density) { triggerOffsetDp.dp.toPx() }

    var elementRootY by remember { mutableFloatStateOf(Float.POSITIVE_INFINITY) }
    var revealed by remember { mutableStateOf(false) }
    val progress = remember { Animatable(0f) }

    LaunchedEffect(scrollState) {
        snapshotFlow { scrollState.value to elementRootY }.collectLatest { (_, rootY) ->
            if (!revealed && rootY < viewportHeightPx - triggerPx) {
                revealed = true
                if (extraDelayMs > 0L) delay(extraDelayMs)
                progress.animateTo(1f, Springs.gentle)
            }
        }
    }

    return this
        .onGloballyPositioned { coords ->
            elementRootY = coords.positionInRoot().y
        }
        .alpha(progress.value)
        .graphicsLayer {
            translationY = (1f - progress.value) * initialOffsetY
        }
}
