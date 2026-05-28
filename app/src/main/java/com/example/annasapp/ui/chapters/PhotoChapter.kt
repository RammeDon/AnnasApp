package com.example.annasapp.ui.chapters

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.PagerState
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.annasapp.R
import com.example.annasapp.ui.motion.Easings
import com.example.annasapp.ui.motion.Haptics
import com.example.annasapp.ui.motion.kenBurns
import com.example.annasapp.ui.motion.pagerParallax
import com.example.annasapp.ui.motion.staggerReveal
import com.example.annasapp.ui.theme.AppPalette
import kotlinx.coroutines.delay
import kotlin.math.abs

/**
 * Painterly Ghibli photo chapter. Layered, back to front:
 *   1) seeded Ken Burns pan/zoom on the photo (parallax depth 0.4)
 *   2) Goth-only moonlit cool wash
 *   3) gradient overlay for text legibility (depth 0.6)
 *   4) Goth-only radial vignette
 *   5) slow-drifting warm light leak (depth 0.7)
 *   6) corner decoration that drifts in and gently spins (depth 1.0)
 *   7) staggered title + body text (depth 1.2)
 *   8) tap-to-discover heart at touch location
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PhotoChapter(
    photoRes: Int,
    cornflowerTitle: String,
    cornflowerBody: String,
    gothTitle: String,
    gothBody: String,
    isGothMode: Boolean,
    pagerState: PagerState,
    page: Int,
    minimalText: Boolean = false,
    cornerIndex: Int = 0,
    modifier: Modifier = Modifier
) {
    val palette = AppPalette.current
    val haptics = Haptics.current()
    val title   = if (isGothMode) gothTitle else cornflowerTitle
    val body    = if (isGothMode) gothBody  else cornflowerBody

    var hearts by remember { mutableStateOf<List<TapHeart>>(emptyList()) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .pointerInput(photoRes) {
                detectTapGestures(onTap = { offset ->
                    val id = System.nanoTime()
                    hearts = hearts + TapHeart(id, offset.x, offset.y)
                    haptics.tapAck()
                })
            }
    ) {
        // 1) Photo with Ken Burns + parallax.
        Image(
            painter            = painterResource(photoRes),
            contentDescription = null,
            contentScale       = ContentScale.Crop,
            colorFilter        = if (isGothMode) {
                ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0.55f) })
            } else null,
            modifier = Modifier
                .fillMaxSize()
                .pagerParallax(pagerState, page, depth = 0.4f)
                .kenBurns(
                    durationMillis = 14_000 + (abs(photoRes) % 5) * 1_400,
                    randomSeed     = photoRes
                )
        )

        // 2) Goth moonlit cool wash.
        if (isGothMode) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0x442A3A6E),
                                Color(0x331A1F4A),
                                Color(0x441A0E1C)
                            )
                        )
                    )
                    .pagerParallax(pagerState, page, depth = 0.5f)
            )
        }

        // 3) Gradient overlay for text legibility.
        val overlayBrush = if (isGothMode) {
            Brush.verticalGradient(
                listOf(
                    Color(0x66000000),
                    Color.Transparent,
                    Color.Transparent,
                    Color(0xCC000000)
                )
            )
        } else {
            Brush.verticalGradient(
                listOf(
                    Color(0x33000000),
                    Color.Transparent,
                    Color.Transparent,
                    Color(0xAA000000)
                )
            )
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(overlayBrush)
                .pagerParallax(pagerState, page, depth = 0.6f)
        )

        // 4) Goth vignette.
        if (isGothMode) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            listOf(Color.Transparent, Color(0x55880808)),
                            radius = 900f
                        )
                    )
            )
        }

        // 5) Warm light leak, slow drift.
        PhotoLightLeak(
            color    = palette.accentWarm,
            seed     = photoRes,
            isGoth   = isGothMode,
            modifier = Modifier
                .fillMaxSize()
                .pagerParallax(pagerState, page, depth = 0.7f)
        )

        // 6) Corner decoration.
        CornerDecoration(
            isGothMode  = isGothMode,
            cornerIndex = cornerIndex,
            modifier    = Modifier
                .fillMaxSize()
                .pagerParallax(pagerState, page, depth = 1.0f)
        )

        // 7) Text — foreground.
        Box(
            modifier = Modifier
                .fillMaxSize()
                .pagerParallax(pagerState, page, depth = 1.2f)
        ) {
            if (minimalText) {
                Text(
                    text      = title,
                    style     = MaterialTheme.typography.headlineLarge,
                    color     = Color.White,
                    textAlign = TextAlign.Center,
                    modifier  = Modifier
                        .align(Alignment.Center)
                        .padding(horizontal = 32.dp)
                        .staggerReveal(index = 0, delayPerItem = 220L)
                )
            } else {
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(start = 24.dp, end = 24.dp, bottom = 28.dp)
                ) {
                    Text(
                        text     = title,
                        style    = MaterialTheme.typography.headlineMedium,
                        color    = Color.White,
                        modifier = Modifier.staggerReveal(index = 1, delayPerItem = 140L)
                    )
                    if (body.isNotEmpty()) {
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text     = body,
                            style    = MaterialTheme.typography.bodyLarge,
                            color    = Color.White.copy(alpha = 0.88f),
                            modifier = Modifier.staggerReveal(index = 2, delayPerItem = 140L)
                        )
                    }
                }
            }
        }

        // 8) Tap-to-discover hearts.
        hearts.forEach { heart ->
            key(heart.id) {
                TapHeartEffect(
                    heart  = heart,
                    color  = palette.accentRose,
                    onDone = { hearts = hearts.filterNot { it.id == heart.id } }
                )
            }
        }
    }
}

/* -------------------------------------------------------------------------- */
/*  Internal pieces                                                            */
/* -------------------------------------------------------------------------- */

private data class TapHeart(val id: Long, val xPx: Float, val yPx: Float)

@Composable
private fun TapHeartEffect(
    heart: TapHeart,
    color: Color,
    onDone: () -> Unit
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(heart.id) {
        progress.animateTo(1f, animationSpec = tween(1500, easing = Easings.exhale))
        onDone()
    }
    Canvas(modifier = Modifier.fillMaxSize()) {
        val p = progress.value
        if (p <= 0f || p >= 1f) return@Canvas
        val sizePx = 28.dp.toPx()
        val grow = (p * 4f).coerceAtMost(1f)
        val rise = sizePx * 2.4f * p
        val alpha = ((1f - p) * 1.4f).coerceIn(0f, 1f)
        val cx = heart.xPx
        val cy = heart.yPx - rise
        val s = sizePx * grow
        rotate(((p - 0.5f) * 10f), Offset(cx, cy)) {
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
            drawPath(path = path, color = color.copy(alpha = alpha * 0.85f))
        }
    }
}

@Composable
private fun PhotoLightLeak(
    color: Color,
    seed: Int,
    isGoth: Boolean,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "photo-leak-$seed")
    val phaseX = ((seed * 0.317f) % 1f).let { if (it < 0f) it + 1f else it }
    val phaseY = ((seed * 0.581f + 0.13f) % 1f).let { if (it < 0f) it + 1f else it }
    val driftX by transition.animateFloat(
        initialValue = phaseX - 0.10f,
        targetValue  = 1.10f - phaseX,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 28_000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "photo-leak-x"
    )
    val driftY by transition.animateFloat(
        initialValue = phaseY * 0.8f,
        targetValue  = 1f - phaseY * 0.8f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 35_000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "photo-leak-y"
    )

    Canvas(modifier = modifier) {
        val cx = size.width * driftX
        val cy = size.height * driftY
        val r = size.minDimension * 0.55f
        val a = if (isGoth) 0.10f else 0.14f
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    color.copy(alpha = a),
                    color.copy(alpha = a * 0.5f),
                    color.copy(alpha = 0f)
                ),
                center = Offset(cx, cy),
                radius = r
            ),
            radius = r,
            center = Offset(cx, cy)
        )
    }
}

@Composable
private fun CornerDecoration(
    isGothMode: Boolean,
    cornerIndex: Int,
    modifier: Modifier = Modifier
) {
    val palette = AppPalette.current
    val transition = rememberInfiniteTransition(label = "corner-decor-$cornerIndex")
    val spin by transition.animateFloat(
        initialValue = 0f,
        targetValue  = if (cornerIndex % 2 == 0) 6f else -6f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 4_800, easing = Easings.softInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "corner-spin"
    )
    val drift = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        delay(420L + (cornerIndex * 120L))
        drift.animateTo(1f, animationSpec = tween(900, easing = Easings.driftIn))
    }

    val iconRes = if (isGothMode) R.drawable.ic_sparkle_burst else R.drawable.ic_cornflower_small
    val tint = if (isGothMode) palette.accentWarm else palette.primary

    // Pick alignment + padding per cornerIndex (rotates clockwise).
    val cornerModifier = Modifier
        .fillMaxSize()
    val (alignment, alignedModifier) = when (cornerIndex % 4) {
        0 -> Alignment.TopEnd to Modifier.padding(top = 28.dp, end = 24.dp)
        1 -> Alignment.BottomEnd to Modifier.padding(bottom = 110.dp, end = 24.dp)
        2 -> Alignment.TopStart to Modifier.padding(top = 28.dp, start = 24.dp)
        else -> Alignment.BottomStart to Modifier.padding(bottom = 110.dp, start = 24.dp)
    }

    Box(modifier = modifier.then(cornerModifier)) {
        Box(
            modifier = Modifier
                .align(alignment)
                .then(alignedModifier)
                .size(44.dp)
                .graphicsLayer {
                    rotationZ = spin
                    scaleX = drift.value
                    scaleY = drift.value
                    alpha = drift.value * 0.85f
                }
        ) {
            Icon(
                painter            = painterResource(iconRes),
                contentDescription = null,
                tint               = tint,
                modifier           = Modifier.fillMaxSize()
            )
        }
    }
}
