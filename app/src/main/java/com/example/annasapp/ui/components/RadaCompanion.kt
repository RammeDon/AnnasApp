package com.example.annasapp.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.annasapp.R
import com.example.annasapp.ui.motion.Easings
import com.example.annasapp.ui.theme.AppPalette
import kotlinx.coroutines.flow.collectLatest
import kotlin.math.abs
import kotlin.math.sin

/** Companion moods. */
enum class RadaMood { Idle, Walking, Sitting, Alert, Sleepy, Happy }

private const val LETTER_CHAPTER_PAGE = 7

/**
 * Rada the cornflower companion — a small mood-driven dog who walks at the
 * bottom of the screen, reacts to chapter context, and rewards taps.
 *
 * Moods:
 *   • Walking — scrolling, default during story/quiz
 *   • Idle    — not scrolling, default
 *   • Sitting — Letter chapter (Cornflower)
 *   • Sleepy  — Letter chapter (Goth) + tiny "z" above her
 *   • Alert   — for ~600ms after a tap
 *   • Happy   — quiz complete: jumps with a spring bounce, ~2s
 */
@Composable
fun RadaCompanion(
    scrollState: ScrollState,
    isGothMode: Boolean,
    currentChapter: Int = 0,
    quizCompleteKey: Int = 0,
    onTap: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val configuration = LocalConfiguration.current
    val density       = LocalDensity.current
    val screenWidthDp = configuration.screenWidthDp
    val palette       = AppPalette.current

    val buffer        = 60f
    val totalPath     = screenWidthDp + buffer
    val movementSpeed = 0.5f

    val walkXDp by remember(scrollState) {
        derivedStateOf {
            val scrollDp = with(density) { scrollState.value.toDp().value }
            ((scrollDp * movementSpeed) % totalPath) - buffer
        }
    }

    // Tap tracking → Alert mood.
    var alertUntilMs by remember { mutableLongStateOf(0L) }
    var nowMs by remember { mutableLongStateOf(System.currentTimeMillis()) }

    LaunchedEffect(Unit) {
        // 4× per second is enough to drive the Alert/Happy windowing.
        while (true) {
            nowMs = System.currentTimeMillis()
            kotlinx.coroutines.delay(220)
        }
    }

    // Happy mood from quiz completion: latched for ~2200ms after the key bumps.
    var happyUntilMs by remember { mutableLongStateOf(0L) }
    LaunchedEffect(quizCompleteKey) {
        if (quizCompleteKey > 0) {
            happyUntilMs = System.currentTimeMillis() + 2_200L
        }
    }

    val isScrolling by remember {
        derivedStateOf { scrollState.isScrollInProgress }
    }

    val mood by remember {
        derivedStateOf {
            when {
                nowMs < happyUntilMs                                   -> RadaMood.Happy
                nowMs < alertUntilMs                                   -> RadaMood.Alert
                currentChapter == LETTER_CHAPTER_PAGE && isGothMode    -> RadaMood.Sleepy
                currentChapter == LETTER_CHAPTER_PAGE                  -> RadaMood.Sitting
                isScrolling                                            -> RadaMood.Walking
                else                                                   -> RadaMood.Idle
            }
        }
    }

    // Continuous walk-cycle wag.
    val transition = rememberInfiniteTransition(label = "rada-wag")
    val wag by transition.animateFloat(
        initialValue  = -3f,
        targetValue   = 3f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 520),
            repeatMode = RepeatMode.Reverse
        ),
        label = "rada-wag-deg"
    )
    // Bat hover (goth mode)
    val batBob by transition.animateFloat(
        initialValue  = -2f,
        targetValue   = 2f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 700),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bat-bob"
    )
    // Slow breath, all moods.
    val breath by transition.animateFloat(
        initialValue  = 0.99f,
        targetValue   = 1.01f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 2_800, easing = Easings.softInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "rada-breath"
    )

    // Happy jump — translateY -8dp via spring.
    val jumpY = remember { Animatable(0f) }
    LaunchedEffect(quizCompleteKey) {
        if (quizCompleteKey > 0) {
            // Three jumps with a settle.
            repeat(3) {
                jumpY.animateTo(-8f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium))
                jumpY.animateTo(0f,  spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium))
            }
        }
    }

    val gothFilter = remember(isGothMode) {
        if (!isGothMode) null
        else ColorFilter.colorMatrix(
            ColorMatrix(
                floatArrayOf(
                    0.95f, 0.10f,  0.00f, 0f, 0f,
                    0.05f, 0.45f,  0.05f, 0f, 0f,
                    0.05f, 0.05f,  0.30f, 0f, 0f,
                    0f,    0f,     0f,    1f, 0f
                )
            )
        )
    }

    // Paw-print trail — a recent ring of positions with ages.
    val trail = remember { mutableStateOf<List<PawPrint>>(emptyList()) }
    LaunchedEffect(Unit) {
        snapshotFlow { walkXDp to mood }
            .collectLatest { (xDp, currentMood) ->
                if (currentMood != RadaMood.Walking) return@collectLatest
                val now = System.currentTimeMillis()
                val lastX = trail.value.lastOrNull()?.xDp
                if (lastX == null || abs(xDp - lastX) > 24f) {
                    val updated = (trail.value + PawPrint(xDp, now)).takeLast(4)
                    trail.value = updated
                }
            }
    }
    // Age out trail prints.
    LaunchedEffect(Unit) {
        while (true) {
            kotlinx.coroutines.delay(200)
            val now = System.currentTimeMillis()
            trail.value = trail.value.filter { now - it.spawnMs < 1_500L }
        }
    }

    // Per-mood transforms applied to the dog image.
    val moodScale = when (mood) {
        RadaMood.Sitting -> 0.95f
        RadaMood.Sleepy  -> 0.95f
        RadaMood.Alert   -> 1.05f
        RadaMood.Happy   -> 1.05f
        else             -> 1.00f
    }
    val moodTranslateY = when (mood) {
        RadaMood.Sitting -> 3f
        RadaMood.Sleepy  -> 3f
        else             -> 0f
    }
    val moodRotate = when (mood) {
        RadaMood.Alert -> 6f
        else           -> 0f
    }
    val moodAlpha = when (mood) {
        RadaMood.Sleepy -> 0.75f
        else            -> 1f
    }
    Box(
        modifier = modifier
            .size(width = 64.dp, height = 36.dp)
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    val now = System.currentTimeMillis()
                    alertUntilMs = now + 600L
                    onTap()
                })
            }
            .offset {
                val sinY = (sin(scrollState.value / 36.0) * 3.0).toFloat()
                IntOffset(
                    x = walkXDp.dp.roundToPx(),
                    y = sinY.dp.roundToPx()
                )
            }
    ) {
        // Paw-print trail behind Rada (Cornflower mode).
        if (!isGothMode) {
            val now = nowMs
            Canvas(modifier = Modifier.fillMaxSize()) {
                for (print in trail.value) {
                    val age = (now - print.spawnMs).toFloat() / 1_500f
                    if (age in 0f..1f) {
                        val alpha = (1f - age) * 0.45f
                        val dx = (print.xDp - walkXDp).dp.toPx()
                        drawCircle(
                            color  = palette.primarySoft.copy(alpha = alpha),
                            radius = 2.dp.toPx(),
                            center = Offset(dx + size.width * 0.5f, size.height * 0.85f)
                        )
                    }
                }
            }
        }

        Image(
            painter            = painterResource(id = R.drawable.ic_rada),
            contentDescription = "Rada the cornflower companion",
            colorFilter        = gothFilter,
            modifier = Modifier
                .size(width = 48.dp, height = 36.dp)
                .align(Alignment.CenterStart)
                .graphicsLayer {
                    val s = moodScale * breath
                    scaleX = s
                    scaleY = s
                    rotationZ = wag * 0.5f + moodRotate
                    translationY = (moodTranslateY + jumpY.value).dp.toPx()
                    alpha = moodAlpha
                }
        )

        if (isGothMode) {
            Icon(
                painter            = painterResource(id = R.drawable.ic_bat_silhouette),
                contentDescription = null,
                tint               = palette.accentWarm,
                modifier = Modifier
                    .size(14.dp)
                    .align(Alignment.TopEnd)
                    .offset { IntOffset(0, batBob.dp.roundToPx()) }
            )
        }

        // Sleepy "z" indicator over Rada.
        AnimatedVisibility(
            visible  = mood == RadaMood.Sleepy,
            enter    = fadeIn(animationSpec = tween(500)),
            exit     = fadeOut(animationSpec = tween(300)),
            modifier = Modifier.align(Alignment.TopEnd)
        ) {
            Text(
                text  = "z",
                style = MaterialTheme.typography.bodyMedium,
                color = palette.accentWarm.copy(alpha = 0.7f)
            )
        }
    }
}

private data class PawPrint(val xDp: Float, val spawnMs: Long)
