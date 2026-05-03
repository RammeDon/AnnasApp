package com.example.annasapp.ui.chapters

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.random.Random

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

private data class Particle(
    val x: Float, val y: Float,
    val vx: Float, val vy: Float,
    val rotation: Float, val rotationSpeed: Float,
    val color: Color
)

private val CONFETTI_COLORS = listOf(
    Color(0xFF6495ED), Color(0xFFF7C5C5), Color(0xFFFFD700),
    Color(0xFF98FB98), Color(0xFFFF69B4), Color(0xFF880808)
)

@Composable
fun QuizChapter(
    isGothMode: Boolean,
    onWrongAnswer: (String) -> Unit,
    onComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    var currentQ      by remember { mutableIntStateOf(0) }
    var selectedIdx   by remember { mutableStateOf<Int?>(null) }
    var showResult    by remember { mutableStateOf(false) }
    var quizComplete  by remember { mutableStateOf(false) }
    var particles     by remember { mutableStateOf<List<Particle>>(emptyList()) }

    LaunchedEffect(quizComplete) {
        if (!quizComplete) return@LaunchedEffect
        particles = (0 until 70).map {
            Particle(
                x             = Random.nextFloat(),
                y             = -Random.nextFloat() * 0.2f,
                vx            = (Random.nextFloat() - 0.5f) * 0.012f,
                vy            = Random.nextFloat() * 0.014f + 0.004f,
                rotation      = Random.nextFloat() * 360f,
                rotationSpeed = (Random.nextFloat() - 0.5f) * 9f,
                color         = CONFETTI_COLORS.random()
            )
        }
        val endTime = System.currentTimeMillis() + 3000
        while (System.currentTimeMillis() < endTime) {
            delay(16)
            particles = particles.map { p ->
                p.copy(
                    x        = p.x + p.vx,
                    y        = p.y + p.vy,
                    rotation = p.rotation + p.rotationSpeed
                )
            }
        }
        particles = emptyList()
        onComplete()
    }

    val background = if (isGothMode) Color(0xFF0A0A0A) else Color(0xFFFAFAF7)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(background)
    ) {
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
                    color = if (isGothMode) Color(0xFF880808) else Color(0xFF1A1A2E),
                    textAlign = TextAlign.Center
                )
                Text(
                    text  = if (isGothMode) "(Answer correctly or face consequences. There are none. But still.)"
                            else "(Hint: very well. You're Mrs. Knowledge.)",
                    style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(36.dp))

                Text(
                    text      = "Question ${currentQ + 1} of ${QUESTIONS.size}",
                    style     = MaterialTheme.typography.labelSmall,
                    color     = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f),
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text      = q.question,
                    style     = MaterialTheme.typography.headlineSmall,
                    color     = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(28.dp))

                q.options.forEachIndexed { idx, option ->
                    val isSelected = selectedIdx == idx
                    val isCorrect  = idx == q.correctIndex
                    val optionColor = when {
                        !showResult || !isSelected -> MaterialTheme.colorScheme.surface
                        isCorrect                  -> Color(0xFF2E7D32)
                        else                       -> Color(0xFFC62828)
                    }
                    val borderColor = when {
                        isGothMode && !showResult  -> Color(0xFF444444)
                        !isGothMode && !showResult -> Color(0xFFDDDDDD)
                        isSelected && isCorrect    -> Color(0xFF4CAF50)
                        isSelected                 -> Color(0xFFF44336)
                        else                       -> Color(0xFFDDDDDD)
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(optionColor)
                            .border(1.dp, borderColor, RoundedCornerShape(12.dp))
                            .clickable(enabled = !showResult) {
                                selectedIdx = idx
                                showResult = true
                                if (idx != q.correctIndex) {
                                    val msg = if (isGothMode)
                                        "Incorrect. Shameful. Try again. 🦇"
                                    else
                                        "That's not it, Mrs. Knowledge 🙄 Try again."
                                    onWrongAnswer(msg)
                                }
                            }
                            .padding(16.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text  = option,
                            style = MaterialTheme.typography.bodyLarge,
                            color = if (showResult && isSelected) Color.White
                                    else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                LaunchedEffect(showResult, currentQ) {
                    if (!showResult) return@LaunchedEffect
                    val isCorrect = selectedIdx == QUESTIONS[currentQ].correctIndex
                    if (isCorrect) {
                        delay(900)
                        if (currentQ < QUESTIONS.lastIndex) {
                            currentQ++
                            selectedIdx = null
                            showResult = false
                        } else {
                            quizComplete = true
                        }
                    } else {
                        delay(1200)
                        selectedIdx = null
                        showResult = false
                    }
                }

            } else {
                Text("🎉", fontSize = 64.sp)
                Spacer(Modifier.height(16.dp))
                Text(
                    text      = if (isGothMode) "You pass. The letter awaits."
                                else "You know us. Swipe for your letter. →",
                    style     = MaterialTheme.typography.headlineSmall,
                    color     = if (isGothMode) Color(0xFF880808) else Color(0xFF1A1A2E),
                    textAlign = TextAlign.Center
                )
            }
        }

        if (particles.isNotEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .drawWithContent {
                        drawContent()
                        particles.forEach { p ->
                            if (p.y > 0f && p.y < 1.1f) {
                                val px = p.x * size.width
                                val py = p.y * size.height
                                rotate(p.rotation, Offset(px, py)) {
                                    drawRect(
                                        color    = p.color,
                                        topLeft  = Offset(px - 7f, py - 4f),
                                        size     = Size(14f, 9f)
                                    )
                                }
                            }
                        }
                    }
            )
        }
    }
}
