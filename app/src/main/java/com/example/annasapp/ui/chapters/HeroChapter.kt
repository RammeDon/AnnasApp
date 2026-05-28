package com.example.annasapp.ui.chapters

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.PagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.annasapp.R
import com.example.annasapp.ui.motion.Easings
import com.example.annasapp.ui.motion.Haptics
import com.example.annasapp.ui.motion.OneShotBurst
import com.example.annasapp.ui.motion.ParticleDrawer
import com.example.annasapp.ui.motion.pagerParallax
import com.example.annasapp.ui.motion.petalShowerSpec
import com.example.annasapp.ui.motion.radialBurstSpec
import com.example.annasapp.ui.motion.staggerReveal
import com.example.annasapp.ui.theme.AppPalette
import kotlinx.coroutines.delay
import java.time.LocalDateTime
import java.time.Month
import java.time.temporal.ChronoUnit
import kotlin.math.cos
import kotlin.math.sin

private val FIRST_DATE = LocalDateTime.of(2026, Month.MARCH, 10, 0, 0, 0)

data class CounterState(val days: Long, val hours: Long, val minutes: Long, val seconds: Long)

fun computeCounter(): CounterState {
    val now = LocalDateTime.now()
    val totalSeconds = ChronoUnit.SECONDS.between(FIRST_DATE, now).coerceAtLeast(0)
    return CounterState(
        days    = totalSeconds / 86400,
        hours   = (totalSeconds % 86400) / 3600,
        minutes = (totalSeconds % 3600) / 60,
        seconds = totalSeconds % 60
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HeroChapter(
    isGothMode: Boolean,
    modifier: Modifier = Modifier,
    pagerState: PagerState? = null,
    page: Int = 0
) {
    val palette = AppPalette.current
    val haptics = Haptics.current()

    var counter by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            counter = System.currentTimeMillis()
        }
    }
    val cs = remember(counter) { computeCounter() }

    // Burst / shower trigger keys — each tap or long-press bumps these.
    var tapBurstKey by remember { mutableStateOf(0) }
    var showerKey by remember { mutableStateOf(0) }

    // Trigger the title reveal on first focus (page-aware so it replays
    // if user returns to the chapter).
    val focusTick = remember { mutableStateOf(0) }
    if (pagerState != null) {
        LaunchedEffect(pagerState) {
            snapshotFlow { pagerState.currentPage == page && pagerState.currentPageOffsetFraction == 0f }
                .collect { focused ->
                    if (focused) focusTick.value++
                }
        }
    } else {
        LaunchedEffect(Unit) { focusTick.value++ }
    }

    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(32.dp)
        ) {
            key(focusTick.value) {
                // Centerpiece — cornflower (cornflower mode) or candle + bat (goth).
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .let { mod ->
                            if (pagerState != null) mod.pagerParallax(pagerState, page, depth = 0.6f)
                            else mod
                        }
                        .pointerInput(isGothMode) {
                            detectTapGestures(onTap = {
                                tapBurstKey++
                                haptics.petalBurst()
                            })
                        }
                ) {
                    if (isGothMode) {
                        GothCenterpiece(modifier = Modifier.fillMaxSize())
                    } else {
                        CornflowerCenterpiece(modifier = Modifier.fillMaxSize())
                    }
                }

                Spacer(Modifier.height(24.dp))

                Text(
                    text      = if (isGothMode) "Annasferatu" else "For Anna",
                    style     = MaterialTheme.typography.displaySmall,
                    color     = palette.ink,
                    textAlign = TextAlign.Center,
                    modifier  = Modifier.staggerReveal(index = 0, delayPerItem = 110L)
                )

                Text(
                    text      = if (isGothMode) "Mrs. Knowledge of Darkness" else "Mrs. Knowledge",
                    style     = MaterialTheme.typography.titleLarge,
                    color     = palette.primary,
                    textAlign = TextAlign.Center,
                    modifier  = Modifier.staggerReveal(index = 1, delayPerItem = 110L)
                )

                Spacer(Modifier.height(40.dp))

                // Day counter — long-press triggers easter-egg shower.
                Box(
                    modifier = Modifier
                        .pointerInput(Unit) {
                            detectTapGestures(onLongPress = {
                                showerKey++
                                haptics.easterEgg()
                            })
                        }
                ) {
                    Text(
                        text      = "${cs.days}",
                        style     = MaterialTheme.typography.displaySmall,
                        color     = palette.primary,
                        textAlign = TextAlign.Center,
                        modifier  = Modifier.staggerReveal(index = 2, delayPerItem = 110L)
                    )
                }
                Text(
                    text      = "days",
                    style     = MaterialTheme.typography.labelSmall.copy(letterSpacing = 3.sp),
                    color     = palette.inkMute,
                    textAlign = TextAlign.Center,
                    modifier  = Modifier.staggerReveal(index = 3, delayPerItem = 110L)
                )

                Spacer(Modifier.height(8.dp))

                // Counter ticking line: animate the seconds digit slide-in.
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.staggerReveal(index = 4, delayPerItem = 110L)
                ) {
                    Text(
                        text  = "%02d hrs · %02d min · ".format(cs.hours, cs.minutes),
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.inkMute
                    )
                    AnimatedContent(
                        targetState = cs.seconds,
                        label = "seconds-tick",
                        transitionSpec = {
                            (slideInVertically(animationSpec = tween(280, easing = Easings.driftIn)) { it / 2 } + fadeIn(animationSpec = tween(220)))
                                .togetherWith(slideOutVertically(animationSpec = tween(260)) { -it / 2 } + fadeOut(animationSpec = tween(220)))
                        }
                    ) { seconds ->
                        Text(
                            text  = "%02d sec".format(seconds),
                            style = MaterialTheme.typography.bodyMedium,
                            color = palette.inkSoft
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))
                Text(
                    text  = if (isGothMode) "since you cursed me. still not complaining."
                            else "and I'd do it all again.",
                    style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                    color = palette.inkSoft,
                    textAlign = TextAlign.Center,
                    modifier  = Modifier.staggerReveal(index = 5, delayPerItem = 110L)
                )
            }
        }

        // Tap-burst — radial burst from screen center.
        if (tapBurstKey > 0) {
            key(tapBurstKey) {
                val burstColors = if (isGothMode) {
                    listOf(palette.accentWarm, palette.primary, palette.primarySoft)
                } else {
                    listOf(palette.primary, palette.primarySoft, palette.accentRose, palette.accentWarm)
                }
                val burstDrawer = if (isGothMode) ParticleDrawer.Ember else ParticleDrawer.Petal
                OneShotBurst(
                    spec = radialBurstSpec(
                        drawer  = burstDrawer,
                        colors  = burstColors,
                        count   = 22,
                        sizeRange = 10f..18f,
                        speed   = 0.55f,
                        lifetimeMs = 1500L
                    ),
                    onDone = { tapBurstKey = 0 }
                )
            }
        }

        // Easter-egg petal/ember shower.
        if (showerKey > 0) {
            key(showerKey) {
                val showerColors = if (isGothMode) {
                    listOf(palette.accentWarm, palette.primary, palette.primarySoft)
                } else {
                    listOf(palette.primary, palette.primarySoft, palette.accentRose, palette.accentWarm)
                }
                val showerDrawer = if (isGothMode) ParticleDrawer.Ember else ParticleDrawer.Petal
                OneShotBurst(
                    spec = petalShowerSpec(
                        drawer = showerDrawer,
                        colors = showerColors,
                        count  = 80,
                        lifetimeMs = 2_400L
                    ),
                    onDone = { showerKey = 0 }
                )
            }
        }
    }
}

/* -------------------------------------------------------------------------- */
/*  Centerpieces                                                               */
/* -------------------------------------------------------------------------- */

@Composable
private fun CornflowerCenterpiece(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "cornflower-sway")
    val sway by transition.animateFloat(
        initialValue  = -2f,
        targetValue   = 2f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 3_800, easing = Easings.softInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "cornflower-sway-deg"
    )
    val pulse by transition.animateFloat(
        initialValue  = 0.97f,
        targetValue   = 1.05f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 2_400, easing = Easings.softInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "cornflower-pulse"
    )

    val bloom = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        bloom.animateTo(1f, animationSpec = tween(900, easing = Easings.driftIn))
    }

    Image(
        painter = painterResource(R.drawable.ic_cornflower),
        contentDescription = "Cornflower",
        modifier = modifier
            .graphicsLayer {
                rotationZ = sway
                val s = pulse * bloom.value
                scaleX = s
                scaleY = s
                alpha = bloom.value
            }
    )
}

@Composable
private fun GothCenterpiece(modifier: Modifier = Modifier) {
    val palette = AppPalette.current

    val transition = rememberInfiniteTransition(label = "candle-flicker")
    val flick by transition.animateFloat(
        initialValue  = 0f,
        targetValue   = 1f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 1_700, easing = Easings.softInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "candle-flick"
    )
    val bob by transition.animateFloat(
        initialValue  = -2f,
        targetValue   = 2f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 1_100, easing = Easings.softInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bat-bob"
    )

    val bloom = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        bloom.animateTo(1f, animationSpec = tween(900, easing = Easings.driftIn))
    }

    Box(modifier = modifier) {
        // Candle flame — procedural three-layer flame.
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer { alpha = bloom.value }
        ) {
            val w = size.width
            val h = size.height
            val baseX = w * 0.5f
            val baseY = h * 0.78f
            val flickerHeight = h * (0.46f + 0.12f * sin(flick * 3.14159f * 2f))
            val flickerWidth  = w * (0.20f + 0.04f * cos(flick * 3.14159f * 2.6f))
            val skew = (flick - 0.5f) * 6f

            fun flamePath(scale: Float, biasY: Float): Path = Path().apply {
                val tipY = baseY - flickerHeight * scale + biasY
                val ctlX = flickerWidth * scale
                moveTo(baseX, baseY)
                cubicTo(
                    baseX - ctlX, baseY - flickerHeight * scale * 0.35f,
                    baseX - ctlX * 0.55f + skew, baseY - flickerHeight * scale * 0.85f,
                    baseX + skew * 0.6f, tipY
                )
                cubicTo(
                    baseX + ctlX * 0.55f + skew, baseY - flickerHeight * scale * 0.85f,
                    baseX + ctlX, baseY - flickerHeight * scale * 0.35f,
                    baseX, baseY
                )
                close()
            }

            // Outer flame — wine ember, soft.
            drawPath(
                path = flamePath(1.05f, 0f),
                brush = Brush.verticalGradient(
                    colors = listOf(palette.accentWarm.copy(alpha = 0.35f), palette.primary.copy(alpha = 0.85f), palette.primaryDeep)
                )
            )
            // Middle flame — bright ember.
            drawPath(
                path = flamePath(0.78f, h * 0.02f),
                brush = Brush.verticalGradient(
                    colors = listOf(palette.accentWarm.copy(alpha = 0.55f), palette.primary)
                )
            )
            // Inner flame — bright bone-yellow core.
            drawPath(
                path = flamePath(0.45f, h * 0.05f),
                brush = Brush.verticalGradient(
                    colors = listOf(palette.accentWarm, palette.accentWarm.copy(alpha = 0.6f))
                )
            )
            // Glow halo.
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        palette.accentWarm.copy(alpha = 0.30f),
                        palette.accentWarm.copy(alpha = 0f)
                    ),
                    center = Offset(baseX, baseY - flickerHeight * 0.6f),
                    radius = w * 0.65f
                ),
                radius = w * 0.65f,
                center = Offset(baseX, baseY - flickerHeight * 0.6f)
            )
        }

        // Bat silhouette hovering above the candle.
        Image(
            painter = painterResource(R.drawable.ic_bat_silhouette),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .size(54.dp)
                .padding(top = 0.dp)
                .graphicsLayer {
                    translationY = bob.dp.toPx()
                    alpha = bloom.value
                }
        )
    }
}

