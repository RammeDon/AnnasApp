package com.example.annasapp.ui.chapters

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.annasapp.ui.motion.Easings
import com.example.annasapp.ui.motion.Haptics
import com.example.annasapp.ui.motion.OneShotBurst
import com.example.annasapp.ui.motion.ParticleDrawer
import com.example.annasapp.ui.motion.petalShowerSpec
import com.example.annasapp.ui.motion.radialBurstSpec
import com.example.annasapp.ui.motion.staggerReveal
import com.example.annasapp.ui.theme.AppPalette
import kotlinx.coroutines.delay

private data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctIndex: Int
)

private val QUESTIONS = listOf(
    QuizQuestion(
        question     = "Finish the sentence:\n\"Don't be so shy, ____\"",
        options      = listOf("Come on over", "Take off your clothes", "It's just a phase", "We're running late"),
        correctIndex = 1
    ),
    QuizQuestion(
        question     = "Who did I look like on our first date?",
        options      = listOf("A lost tourist", "Zelensky", "A philosophy professor", "Edward Cullen"),
        correctIndex = 1
    )
)

@Composable
fun QuizChapter(
    isGothMode: Boolean,
    onWrongAnswer: (String) -> Unit,
    onComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = AppPalette.current
    val haptics = Haptics.current()

    var currentQ      by rememberSaveable { mutableIntStateOf(0) }
    var selectedIdx   by remember { mutableStateOf<Int?>(null) }
    var showResult    by rememberSaveable { mutableStateOf(false) }
    var quizComplete  by rememberSaveable { mutableStateOf(false) }
    var wrongShakeKey by remember { mutableIntStateOf(0) }
    var correctBurstKey by remember { mutableIntStateOf(0) }
    var completionBurstKey by remember { mutableIntStateOf(0) }

    LaunchedEffect(showResult, currentQ) {
        if (!showResult || quizComplete) return@LaunchedEffect
        val isCorrect = selectedIdx == QUESTIONS[currentQ].correctIndex
        if (isCorrect) {
            haptics.quizCorrect()
            correctBurstKey++
            delay(900)
            if (currentQ < QUESTIONS.lastIndex) {
                currentQ++
                selectedIdx = null
                showResult = false
            } else {
                quizComplete = true
            }
        } else {
            haptics.quizWrong()
            wrongShakeKey++
            delay(1200)
            selectedIdx = null
            showResult = false
        }
    }

    // Fire the completion burst once quiz is solved.
    LaunchedEffect(quizComplete) {
        if (quizComplete) {
            completionBurstKey++
            delay(3_400L)
            onComplete()
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (!quizComplete) {
                val q = QUESTIONS[currentQ]

                Text(
                    text  = if (isGothMode) "The Dark Inquisition" else "How Well Do You Know Us?",
                    style = MaterialTheme.typography.headlineMedium,
                    color = palette.primary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.staggerReveal(index = 0, delayPerItem = 100L)
                )
                Text(
                    text  = if (isGothMode) "(Answer correctly or face consequences. There are none. But still.)"
                            else "(Hint: very well. You're Mrs. Knowledge.)",
                    style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                    color = palette.inkSoft,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.staggerReveal(index = 1, delayPerItem = 100L)
                )

                Spacer(Modifier.height(36.dp))

                key(currentQ) {
                    Text(
                        text      = "Question ${currentQ + 1} of ${QUESTIONS.size}",
                        style     = MaterialTheme.typography.labelSmall,
                        color     = palette.inkMute,
                        textAlign = TextAlign.Center,
                        modifier  = Modifier.staggerReveal(index = 0, delayPerItem = 80L)
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text      = q.question,
                        style     = MaterialTheme.typography.headlineSmall,
                        color     = palette.ink,
                        textAlign = TextAlign.Center,
                        modifier  = Modifier.staggerReveal(index = 1, delayPerItem = 80L)
                    )

                    Spacer(Modifier.height(28.dp))

                    // Shake amplitude: shared across cards; only the SELECTED card shakes.
                    val shake = remember { Animatable(0f) }
                    LaunchedEffect(wrongShakeKey) {
                        if (wrongShakeKey > 0) {
                            shake.snapTo(0f)
                            shake.animateTo(-5f, tween(40))
                            shake.animateTo(5f,  tween(40))
                            shake.animateTo(-4f, tween(40))
                            shake.animateTo(3f,  tween(40))
                            shake.animateTo(0f,  tween(45))
                        }
                    }

                    q.options.forEachIndexed { idx, option ->
                        val isSelected = selectedIdx == idx
                        val isCorrect  = idx == q.correctIndex
                        val interaction = remember { MutableInteractionSource() }
                        val pressed by interaction.collectIsPressedAsState()
                        val pressScale by animateFloatAsState(
                            targetValue   = if (pressed) 0.97f else 1f,
                            animationSpec = tween(120, easing = Easings.softInOut),
                            label         = "press-scale-$idx"
                        )
                        AnswerCard(
                            text         = option,
                            isSelected   = isSelected,
                            isCorrect    = isCorrect,
                            showResult   = showResult,
                            palette      = palette,
                            interaction  = interaction,
                            scale        = pressScale,
                            shakeOffset  = if (isSelected && showResult && !isCorrect) shake.value else 0f,
                            staggerIndex = idx + 2,
                            onClick      = {
                                if (!showResult) {
                                    selectedIdx = idx
                                    showResult = true
                                    haptics.tapAck()
                                    if (idx != q.correctIndex) {
                                        val msg = if (isGothMode)
                                            "Incorrect. Shameful. Try again. 🦇"
                                        else
                                            "That's not it, Mrs. Knowledge 🙄 Try again."
                                        onWrongAnswer(msg)
                                    }
                                }
                            }
                        )
                    }
                }
            } else {
                Text("🎉", fontSize = 64.sp)
                Spacer(Modifier.height(16.dp))
                Text(
                    text      = if (isGothMode) "You pass. The letter awaits."
                                else "You know us. Swipe for your letter. →",
                    style     = MaterialTheme.typography.headlineSmall,
                    color     = palette.primary,
                    textAlign = TextAlign.Center
                )
            }
        }

        // Correct-answer bloom — radial gold flash from screen center, brief.
        if (correctBurstKey > 0) {
            key(correctBurstKey) {
                CorrectBloom(
                    color  = palette.accentWarm,
                    onDone = { /* no-op; bloom self-disposes */ }
                )
                OneShotBurst(
                    spec = radialBurstSpec(
                        drawer  = if (isGothMode) ParticleDrawer.Ember else ParticleDrawer.Petal,
                        colors  = if (isGothMode) listOf(palette.accentWarm, palette.primary)
                                  else listOf(palette.primary, palette.primarySoft, palette.accentRose, palette.accentWarm),
                        count   = 10,
                        sizeRange = 8f..14f,
                        speed   = 0.45f,
                        lifetimeMs = 1200L
                    ),
                    onDone = { }
                )
            }
        }

        // Completion confetti — palette-true petal/ember shower.
        if (completionBurstKey > 0) {
            key(completionBurstKey) {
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
                        lifetimeMs = 3_000L
                    ),
                    onDone = { }
                )
                // Brief warm glow swell behind the completion text.
                WarmGlowSwell(color = palette.accentWarm)
            }
        }
    }
}

@Composable
private fun AnswerCard(
    text: String,
    isSelected: Boolean,
    isCorrect: Boolean,
    showResult: Boolean,
    palette: com.example.annasapp.ui.theme.AppColors,
    interaction: MutableInteractionSource,
    scale: Float,
    shakeOffset: Float,
    staggerIndex: Int,
    onClick: () -> Unit
) {
    val cardColor = when {
        !showResult || !isSelected     -> palette.surface
        isCorrect                       -> Color(0xFF2E7D32)
        else                            -> Color(0xFFC62828)
    }
    val borderColor = when {
        !showResult                     -> palette.border
        isSelected && isCorrect         -> Color(0xFF4CAF50)
        isSelected                      -> Color(0xFFF44336)
        else                            -> palette.border
    }
    val textColor = when {
        showResult && isSelected        -> Color.White
        else                            -> palette.ink
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                translationX = shakeOffset.dp.toPx()
            }
            .staggerReveal(index = staggerIndex, delayPerItem = 80L)
            .clip(RoundedCornerShape(12.dp))
            .background(cardColor)
            .border(1.dp, borderColor, RoundedCornerShape(12.dp))
            .clickable(
                interactionSource = interaction,
                indication        = null,
                enabled           = !showResult,
                onClick           = onClick
            )
            .padding(16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            text  = text,
            style = MaterialTheme.typography.bodyLarge,
            color = textColor
        )
    }
}

@Composable
private fun CorrectBloom(color: Color, onDone: () -> Unit) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        progress.animateTo(1f, tween(550, easing = Easings.pop))
        onDone()
    }
    Canvas(modifier = Modifier.fillMaxSize()) {
        val p = progress.value
        if (p <= 0f || p >= 1f) return@Canvas
        val curve = if (p < 0.4f) p / 0.4f else (1f - p) / 0.6f
        val r = size.minDimension * 0.55f * (0.2f + 0.8f * p)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    color.copy(alpha = 0.30f * curve),
                    color.copy(alpha = 0f)
                ),
                center = Offset(size.width * 0.5f, size.height * 0.5f),
                radius = r
            ),
            radius = r,
            center = Offset(size.width * 0.5f, size.height * 0.5f)
        )
    }
}

@Composable
private fun WarmGlowSwell(color: Color) {
    val transition = rememberInfiniteTransition(label = "warm-swell")
    val breath by transition.animateFloat(
        initialValue  = 0.2f,
        targetValue   = 1.0f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 1_800, easing = Easings.softInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "warm-swell-breath"
    )
    Canvas(modifier = Modifier.fillMaxSize()) {
        val r = size.maxDimension * 0.55f
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    color.copy(alpha = 0.12f * breath),
                    color.copy(alpha = 0f)
                ),
                center = Offset(size.width * 0.5f, size.height * 0.5f),
                radius = r
            ),
            radius = r,
            center = Offset(size.width * 0.5f, size.height * 0.5f)
        )
    }
}

