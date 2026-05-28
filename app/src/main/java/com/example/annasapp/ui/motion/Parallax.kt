package com.example.annasapp.ui.motion

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.pager.PagerState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer

/**
 * Translate horizontally during a pager swipe by `depth * width`. Photo
 * at depth 0.4 + text card at depth 1.2 produces real foreground/background
 * separation, like swiping a deck of cards over a backdrop.
 *
 * Sign convention: when swiping forward (positive offset to next page),
 * content with depth > 1 moves out faster (foreground), content with
 * depth < 1 lags behind (background).
 */
@OptIn(ExperimentalFoundationApi::class)
fun Modifier.pagerParallax(
    state: PagerState,
    page: Int,
    depth: Float = 0.5f
): Modifier = graphicsLayer {
    val offset = (state.currentPage - page) + state.currentPageOffsetFraction
    translationX = -offset * size.width * depth
}
