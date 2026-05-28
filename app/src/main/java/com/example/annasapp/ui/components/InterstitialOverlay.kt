package com.example.annasapp.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.PagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import com.example.annasapp.ui.motion.Easings
import com.example.annasapp.ui.motion.Haptics
import com.example.annasapp.ui.theme.AppPalette
import kotlinx.coroutines.flow.collectLatest
import kotlin.math.abs

/**
 * Reads the pager swipe state and renders three connective beats:
 *   • a soft warm edge glow on the leading edge while the user drags
 *   • a `chapterSettle` haptic when the swipe crosses the commitment threshold
 *   • a full-screen warm "arrival" pulse once a new chapter has settled
 *
 * Has no input handlers; touches pass straight through to the pager.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun InterstitialOverlay(
    pagerState: PagerState,
    modifier: Modifier = Modifier
) {
    val palette = AppPalette.current
    val haptics = Haptics.current()

    // Visible-but-subtle warm edge glow whose intensity follows |offsetFraction|.
    val glow = remember { mutableFloatStateOf(0f) }
    val arrival = remember { Animatable(0f) }
    val crossed = remember { mutableFloatStateOf(0f) } // sign of the last commit; resets on settle.

    LaunchedEffect(pagerState) {
        var lastSettled = pagerState.currentPage
        snapshotFlow {
            Triple(pagerState.currentPage, pagerState.currentPageOffsetFraction, pagerState.isScrollInProgress)
        }.collectLatest { (page, offset, _) ->
            val mag = abs(offset).coerceAtMost(0.5f) / 0.5f
            glow.floatValue = mag
            val signed = offset

            // Trigger haptic exactly once each time |offset| crosses 0.5 going up.
            if (abs(signed) >= 0.5f && abs(crossed.floatValue) < 0.5f) {
                crossed.floatValue = signed
                haptics.chapterSettle()
            }
            if (abs(signed) < 0.05f && crossed.floatValue != 0f) {
                crossed.floatValue = 0f
            }

            // When the pager settles on a new page, fire the arrival pulse once.
            if (offset == 0f && page != lastSettled) {
                lastSettled = page
                arrival.snapTo(0f)
                arrival.animateTo(
                    targetValue   = 1f,
                    animationSpec = tween(durationMillis = 380, easing = Easings.softInOut)
                )
                arrival.snapTo(0f)
            }
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val mag = glow.floatValue
        if (mag > 0.001f) {
            // Edge glow: leading-edge vertical gradient on the side the user is dragging FROM.
            // Positive offset = next page incoming from right; glow rendered on the right edge.
            val leftSide = abs(pagerState.currentPageOffsetFraction) > 0f &&
                pagerState.currentPageOffsetFraction < 0f
            val band = size.width * 0.30f
            val brush = if (leftSide) {
                Brush.horizontalGradient(
                    colors = listOf(
                        palette.accentWarm.copy(alpha = 0.18f * mag),
                        palette.accentWarm.copy(alpha = 0f)
                    ),
                    startX = 0f,
                    endX   = band
                )
            } else {
                Brush.horizontalGradient(
                    colors = listOf(
                        palette.accentWarm.copy(alpha = 0f),
                        palette.accentWarm.copy(alpha = 0.18f * mag)
                    ),
                    startX = size.width - band,
                    endX   = size.width
                )
            }
            drawRect(brush = brush)
        }

        val ap = arrival.value
        if (ap > 0.001f) {
            // Brief arrival pulse: bloom-curve warm wash.
            val curve = if (ap < 0.5f) ap * 2f else (1f - ap) * 2f
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        palette.accentWarm.copy(alpha = 0.09f * curve),
                        palette.accentWarm.copy(alpha = 0f)
                    ),
                    center = Offset(size.width * 0.5f, size.height * 0.5f),
                    radius = size.maxDimension * 0.75f
                ),
                radius = size.maxDimension * 0.75f,
                center = Offset(size.width * 0.5f, size.height * 0.5f)
            )
        }
    }
}
