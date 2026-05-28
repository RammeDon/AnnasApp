package com.example.annasapp.ui.chapters

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.annasapp.R
import com.example.annasapp.ui.motion.Easings
import com.example.annasapp.ui.motion.scrollReveal
import com.example.annasapp.ui.motion.staggerReveal
import com.example.annasapp.ui.theme.AppPalette

private data class StoryBeat(val emoji: String, val cornflower: String, val goth: String)

private val STORY_BEATS = listOf(
    StoryBeat("🏠", "It started with a neighbour. Julia. Or Olivia. We still don't know.",
                    "It began with a chaotic neighbour of disputed name. Classic villain origin story."),
    StoryBeat("🎵", "Our first date had Sabrina Carpenter energy and you know it.",
                    "Sabrina Carpenter played. You pretended you weren't vibing. You were vibing."),
    StoryBeat("🫑", "You love red bell pepper. I remember everything.",
                    "You love red bell pepper. I love that you're completely unashamed about it."),
    StoryBeat("🧛", "You have opinions about Twilight. Strong ones. I love that about you.",
                    "Your Twilight opinions are controversial and I'm here for every single one of them."),
    StoryBeat("💬", "\"C'mon.\" — Us, constantly, since Day 1.",
                    "\"C'mon.\" — Our first language. Still our best one."),
    StoryBeat("🧶", "You just started knitting. Mrs. Knowledge adds another skill like it's nothing.",
                    "You knit now. In the dark, probably. Terrifying. Impressive. Perfect."),
    StoryBeat("❤️", "Your favorite place is in my arms. Mine is anywhere you are.",
                    "You say your favorite place is in my arms. I say that's the best curse I've ever had.")
)

@Composable
fun OurStoryChapter(isGothMode: Boolean, modifier: Modifier = Modifier) {
    val palette = AppPalette.current
    val scrollState = rememberScrollState()
    val transition = rememberInfiniteTransition(label = "story-sprig")
    val sprigRotate by transition.animateFloat(
        initialValue  = -3f,
        targetValue   = 3f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 5_400, easing = Easings.softInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sprig-rotate"
    )

    Box(modifier = modifier.fillMaxSize()) {
        // Vertical drawn thread that traces from the top, drawing further down
        // as the user scrolls. Sits behind the content column.
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawBehind {
                    val maxScroll = scrollState.maxValue.coerceAtLeast(1).toFloat()
                    val progress = (scrollState.value.toFloat() / maxScroll).coerceIn(0f, 1f)
                    // Always draw at least 0.25 to anchor the eye; grows with scroll.
                    val drawnFraction = 0.25f + 0.75f * progress
                    val threadX = 36.dp.toPx()
                    val topY = 132.dp.toPx()
                    val bottomY = size.height * drawnFraction
                    if (bottomY > topY) {
                        drawLine(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    palette.primary.copy(alpha = 0.5f),
                                    palette.primary.copy(alpha = 0.25f),
                                    palette.primary.copy(alpha = 0f)
                                ),
                                startY = topY,
                                endY   = bottomY
                            ),
                            start = Offset(threadX, topY),
                            end   = Offset(threadX, bottomY),
                            strokeWidth = 1.5.dp.toPx()
                        )
                    }
                }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 28.dp, vertical = 40.dp)
        ) {
            Text(
                text  = if (isGothMode) "The Dark Origin Story" else "Our Story",
                style = MaterialTheme.typography.displaySmall,
                color = palette.primary,
                modifier = Modifier.staggerReveal(index = 0, delayPerItem = 120L)
            )
            Text(
                text  = if (isGothMode) "the chaos that started it all." else "how we got here.",
                style = MaterialTheme.typography.titleLarge.copy(fontStyle = FontStyle.Italic),
                color = palette.inkSoft,
                modifier = Modifier.staggerReveal(index = 1, delayPerItem = 120L)
            )

            Spacer(Modifier.height(32.dp))

            STORY_BEATS.forEachIndexed { index, beat ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp)
                        .scrollReveal(
                            scrollState     = scrollState,
                            triggerOffsetDp = 80,
                            initialOffsetY  = 28f,
                            extraDelayMs    = if (index < 2) 220L + index * 100L else 0L
                        ),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.Start
                ) {
                    Text(
                        text     = beat.emoji,
                        fontSize = 22.sp,
                        modifier = Modifier
                            .padding(end = 14.dp, top = 2.dp)
                            .graphicsLayer {
                                // Subtle multi-rate scroll — emoji nudges ahead of the text.
                                translationY = -(scrollState.value * 0.04f)
                            }
                    )
                    Text(
                        text  = if (isGothMode) beat.goth else beat.cornflower,
                        style = MaterialTheme.typography.bodyLarge,
                        color = palette.ink.copy(alpha = 0.9f)
                    )
                }
                if (index < STORY_BEATS.lastIndex) {
                    SprigDivider(
                        rotationDeg = sprigRotate + (index * 7f),
                        modifier = Modifier.padding(start = 16.dp, top = 6.dp, bottom = 6.dp)
                    )
                }
            }
            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
private fun SprigDivider(rotationDeg: Float, modifier: Modifier = Modifier) {
    val palette = AppPalette.current
    Box(modifier = modifier, contentAlignment = Alignment.CenterStart) {
        Icon(
            painter            = painterResource(R.drawable.ic_cornflower_sprig),
            contentDescription = null,
            tint               = palette.primary.copy(alpha = 0.55f),
            modifier = Modifier
                .size(28.dp)
                .graphicsLayer { rotationZ = rotationDeg }
        )
    }
}
