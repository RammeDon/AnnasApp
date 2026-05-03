package com.example.annasapp.ui.chapters

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
    val background = if (isGothMode) {
        Brush.verticalGradient(listOf(Color(0xFF0A0A0A), Color(0xFF140A0A)))
    } else {
        Brush.verticalGradient(listOf(Color(0xFFF5F8FF), Color(0xFFFAFAF7)))
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 28.dp, vertical = 40.dp)
    ) {
        Text(
            text  = if (isGothMode) "The Dark Origin Story" else "Our Story",
            style = MaterialTheme.typography.displaySmall,
            color = if (isGothMode) Color(0xFF880808) else Color(0xFF1A1A2E)
        )
        Text(
            text  = if (isGothMode) "the chaos that started it all." else "how we got here.",
            style = MaterialTheme.typography.titleLarge.copy(fontStyle = FontStyle.Italic),
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f)
        )

        Spacer(Modifier.height(32.dp))

        STORY_BEATS.forEachIndexed { index, beat ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.Start
            ) {
                Text(
                    text     = beat.emoji,
                    fontSize = 22.sp,
                    modifier = Modifier.padding(end = 14.dp, top = 2.dp)
                )
                Text(
                    text  = if (isGothMode) beat.goth else beat.cornflower,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.9f)
                )
            }
            if (index < STORY_BEATS.lastIndex) {
                HorizontalDivider(
                    modifier  = Modifier.padding(vertical = 4.dp),
                    thickness = 0.5.dp,
                    color     = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f)
                )
            }
        }
    }
}
