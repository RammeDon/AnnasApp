package com.example.annasapp.ui.chapters

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.annasapp.R
import com.example.annasapp.ui.motion.Easings
import com.example.annasapp.ui.motion.Haptics
import com.example.annasapp.ui.motion.ParticleDrawer
import com.example.annasapp.ui.motion.ParticleField
import com.example.annasapp.ui.motion.ParticleSpec
import com.example.annasapp.ui.motion.scrollReveal
import com.example.annasapp.ui.theme.AppPalette
import com.example.annasapp.ui.theme.LetterTextStyle
import kotlinx.coroutines.flow.collectLatest
import kotlin.random.Random

private const val CORNFLOWER_LETTER = """For Anna,

I don't have a reason for this app. That's the point.

You were introduced to me by a neighbour who couldn't decide on a name — Julia, Olivia, whoever she is — and somehow that chaos brought me the least chaotic person I know. You.

I notice things. I notice the way you look at me — that look, you know the one — and I don't think you realise what it does. I notice your laugh. How it's completely uncontrollable and absolutely contagious and how it makes everything better without even trying. I notice that you love red bell pepper, that you have strong Twilight opinions, that Sabrina Carpenter lives in a special corner of your world.

You're learning to knit now. Mrs. Knowledge, quietly adding another skill like it costs you nothing. A strong, independent, remarkable Ukrainian woman who somehow decided I was worth her time.

I'm not going to pretend I have the words for what this is. I'll just say: your favourite place is in my arms, and I hope it stays that way for a very long time.

C'mon.

— Me (and Rada 🐾)"""

private const val GOTH_LETTER = """For Annasferatu,

I made you an app. Don't read into it.

(Read into it.)

A neighbour with a disputed identity brought us together. Chaotic beginning. Cinematic, honestly. Very Twilight of us.

I've been cataloguing evidence of your perfection like a villain building a case. That look you give me — the death stare, the one from chapter two — that haunts me. Your laugh echoes in rooms long after you've left. The fact that you're learning to knit now, like some kind of gothic domestic goddess. The red bell pepper thing. All of it. Filed. Archived. Treasured.

You're Mrs. Knowledge. A Ukrainian shadow scholar with an iron character and a Sabrina Carpenter playlist. You walked into my life and made it significantly better and slightly more dangerous.

Your favourite place is in my arms. Mine is wherever you decide to haunt next.

C'mon.

— Me (and Rada 🦇)"""

private const val CORNFLOWER_HIDDEN_PS = "p.s. you'll always be my favorite chapter."
private const val GOTH_HIDDEN_PS       = "p.s. eternally yours, willingly haunted."

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun LoveLetterChapter(
    isGothMode: Boolean,
    modifier: Modifier = Modifier,
    pagerState: PagerState? = null,
    page: Int = 7
) {
    val palette = AppPalette.current
    val haptics = Haptics.current()
    val scrollState = rememberScrollState()

    val unfold = remember { Animatable(0f) }
    var unfoldStarted by remember { mutableStateOf(false) }
    var hiddenRevealed by remember { mutableStateOf(false) }

    // Trigger unfold on first focus.
    LaunchedEffect(pagerState) {
        if (pagerState == null) {
            unfold.animateTo(1f, tween(900, easing = Easings.softInOut))
            haptics.letterArrived()
            unfoldStarted = true
            return@LaunchedEffect
        }
        snapshotFlow { pagerState.currentPage == page && pagerState.currentPageOffsetFraction == 0f }
            .collectLatest { focused ->
                if (focused && !unfoldStarted) {
                    unfoldStarted = true
                    unfold.animateTo(1f, tween(900, easing = Easings.softInOut))
                    haptics.letterArrived()
                }
            }
    }

    val letterText = if (isGothMode) GOTH_LETTER else CORNFLOWER_LETTER
    val paragraphs = remember(letterText) { letterText.split("\n\n") }

    Box(modifier = modifier.fillMaxSize()) {
        // Breathing warm glow stays static behind everything.
        BreathingGlow(
            color    = palette.accentWarm,
            modifier = Modifier.fillMaxSize()
        )

        // The "paper" — paper texture + text unfold together as one rigid panel.
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    rotationX = (1f - unfold.value) * -78f
                    cameraDistance = 16f * density
                    alpha = (unfold.value * 1.6f).coerceAtMost(1f)
                    transformOrigin = androidx.compose.ui.graphics.TransformOrigin(0.5f, 0.0f)
                }
        ) {
            PaperTexture(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp, vertical = 18.dp)
                    .clip(androidx.compose.foundation.shape.RoundedCornerShape(18.dp))
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(horizontal = 32.dp, vertical = 48.dp)
            ) {
            // Header — "A Letter" title + clickable cornflower for the hidden p.s.
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text  = "A Letter",
                    style = MaterialTheme.typography.displaySmall,
                    color = palette.primary
                )
                Box(modifier = Modifier.weight(1f))
                Icon(
                    painter            = painterResource(R.drawable.ic_cornflower_small),
                    contentDescription = "Tap for a secret",
                    tint               = palette.primary,
                    modifier = Modifier
                        .size(28.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication        = null
                        ) {
                            if (!hiddenRevealed) {
                                hiddenRevealed = true
                                haptics.easterEgg()
                            }
                        }
                )
            }
            Spacer(Modifier.height(4.dp))
            HorizontalDivider(color = palette.primary.copy(alpha = 0.3f), thickness = 1.dp)
            Spacer(Modifier.height(32.dp))

            // Paragraph-by-paragraph reveal. First three paragraphs cascade
            // on initial focus; the rest reveal as they scroll into view.
            paragraphs.forEachIndexed { index, paragraph ->
                val delay = if (index < 3) index * 160L + 360L else (index - 3) * 60L
                Text(
                    text  = paragraph,
                    style = LetterTextStyle,
                    color = palette.ink,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 22.dp)
                        .scrollReveal(
                            scrollState     = scrollState,
                            triggerOffsetDp = 90,
                            initialOffsetY  = 24f,
                            extraDelayMs    = delay
                        )
                )
            }

            // Hand-drawn underline below the signature once it scrolls in.
            SignatureUnderline(
                scrollState = scrollState,
                color       = palette.primary,
                modifier    = Modifier.fillMaxWidth().padding(horizontal = 8.dp)
            )

            // Hidden p.s. easter egg.
            AnimatedVisibility(
                visible = hiddenRevealed,
                enter   = fadeIn(animationSpec = tween(700, easing = Easings.exhale))
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(top = 24.dp)) {
                    HorizontalDivider(
                        color     = palette.primary.copy(alpha = 0.18f),
                        thickness = 0.5.dp
                    )
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text  = if (isGothMode) GOTH_HIDDEN_PS else CORNFLOWER_HIDDEN_PS,
                        style = LetterTextStyle.copy(fontStyle = FontStyle.Italic),
                        color = palette.inkSoft,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(Modifier.height(48.dp))
            HorizontalDivider(color = palette.primary.copy(alpha = 0.2f), thickness = 0.5.dp)
            Spacer(Modifier.height(16.dp))
            }
        }

        // Drifting petals/embers above the letter (don't unfold with the paper).
        val ambientLetterSpec = remember(palette) {
            ParticleSpec(
                drawer            = if (palette.isGoth) ParticleDrawer.Ember else ParticleDrawer.Petal,
                colors            = if (palette.isGoth) {
                    listOf(palette.accentWarm, palette.primary, palette.primarySoft)
                } else {
                    listOf(palette.primarySoft, palette.accentRose, palette.accentWarm)
                },
                maxCount          = 8,
                spawnRatePerSec   = 0.6f,
                lifetimeMsMin     = 11_000L,
                lifetimeMsMax     = 18_000L,
                sizeDpMin         = 7f,
                sizeDpMax         = 12f,
                alphaMin          = 0.18f,
                alphaMax          = 0.42f,
                originYMin        = 1.02f,
                originYMax        = 1.10f,
                velocityYMin      = -0.030f,
                velocityYMax      = -0.012f,
                velocityXMin      = -0.010f,
                velocityXMax      = 0.010f,
                rotationSpeedMin  = -25f,
                rotationSpeedMax  = 25f
            )
        }
        ParticleField(
            spec     = ambientLetterSpec,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 18.dp)
                .clip(androidx.compose.foundation.shape.RoundedCornerShape(18.dp))
        )

        // Subtle fold-crease shadow over the letter while it unfolds.
        if (unfold.value < 0.98f) {
            val creaseAlpha = (1f - unfold.value) * 0.35f
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = creaseAlpha),
                                Color.Transparent,
                                Color.Black.copy(alpha = creaseAlpha * 0.7f),
                                Color.Transparent
                            )
                        )
                    )
            )
        }
    }
}

/* -------------------------------------------------------------------------- */
/*  Paper texture                                                              */
/* -------------------------------------------------------------------------- */

@Composable
private fun PaperTexture(modifier: Modifier = Modifier) {
    val palette = AppPalette.current
    val baseColor = if (palette.isGoth) Color(0xFF1F1018) else Color(0xFFFBF3E1)
    val tintTop = if (palette.isGoth) Color(0xFF2C1722) else Color(0xFFFEF8EB)
    val tintBottom = if (palette.isGoth) Color(0xFF160B14) else Color(0xFFF1E5CA)
    val noise = if (palette.isGoth) Color(0xFF3C1F2C) else Color(0xFFD9C8A0)

    // Deterministic noise — same seed → same paper, no per-frame allocation.
    val dots = remember(palette.isGoth) {
        val rng = Random(if (palette.isGoth) 42 else 137)
        List(600) {
            Triple(rng.nextFloat(), rng.nextFloat(), rng.nextFloat() * 0.6f + 0.2f)
        }
    }

    Box(
        modifier = modifier
            .background(
                Brush.verticalGradient(colors = listOf(tintTop, baseColor, tintBottom))
            )
            .drawWithContent {
                drawContent()
                for ((nx, ny, a) in dots) {
                    drawCircle(
                        color  = noise.copy(alpha = a * 0.18f),
                        radius = 0.7.dp.toPx(),
                        center = Offset(nx * size.width, ny * size.height)
                    )
                }
            }
    )
}

/* -------------------------------------------------------------------------- */
/*  Breathing glow                                                             */
/* -------------------------------------------------------------------------- */

@Composable
private fun BreathingGlow(color: Color, modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "letter-breath")
    val breath by transition.animateFloat(
        initialValue  = 0.0f,
        targetValue   = 1.0f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 6_200, easing = Easings.softInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "letter-breath-progress"
    )
    Canvas(modifier = modifier) {
        val a = 0.05f + 0.07f * breath
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    color.copy(alpha = a),
                    color.copy(alpha = 0f)
                ),
                center = Offset(size.width * 0.5f, size.height * 0.4f),
                radius = size.maxDimension * 0.70f
            ),
            radius = size.maxDimension * 0.70f,
            center = Offset(size.width * 0.5f, size.height * 0.4f)
        )
    }
}

/* -------------------------------------------------------------------------- */
/*  Signature underline                                                        */
/* -------------------------------------------------------------------------- */

@Composable
private fun SignatureUnderline(
    scrollState: androidx.compose.foundation.ScrollState,
    color: Color,
    modifier: Modifier = Modifier
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        // Cascade-after-paragraphs delay — by the time the user lingers on the
        // signature, the stroke is already drawing itself.
        kotlinx.coroutines.delay(1_900L)
        progress.animateTo(1f, tween(900, easing = Easings.exhale))
    }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(20.dp)
            .scrollReveal(scrollState, triggerOffsetDp = 120, initialOffsetY = 12f)
    ) {
        val drawn = progress.value
        if (drawn <= 0.001f) return@Canvas
        val w = size.width * 0.42f * drawn
        val cy = size.height * 0.5f
        val startX = size.width * 0.06f
        val midX = startX + w * 0.5f
        val endX = startX + w
        val path = Path().apply {
            moveTo(startX, cy)
            cubicTo(
                startX + w * 0.25f, cy - 3.dp.toPx(),
                midX - w * 0.10f, cy + 2.dp.toPx(),
                midX, cy
            )
            cubicTo(
                midX + w * 0.20f, cy - 2.dp.toPx(),
                endX - w * 0.20f, cy + 3.dp.toPx(),
                endX, cy
            )
        }
        drawPath(
            path = path,
            color = color.copy(alpha = 0.65f),
            style = Stroke(
                width = 1.8.dp.toPx(),
                pathEffect = PathEffect.cornerPathEffect(8f)
            )
        )
    }
}

