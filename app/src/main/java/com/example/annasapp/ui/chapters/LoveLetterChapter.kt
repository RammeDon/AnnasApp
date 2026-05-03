package com.example.annasapp.ui.chapters

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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

private val letterStyle = TextStyle(
    fontFamily   = FontFamily.Serif,
    fontStyle    = FontStyle.Italic,
    fontWeight   = FontWeight.Normal,
    fontSize     = 18.sp,
    lineHeight   = 32.sp,
    letterSpacing = 0.2.sp
)

@Composable
fun LoveLetterChapter(isGothMode: Boolean, modifier: Modifier = Modifier) {
    val background = if (isGothMode) Color(0xFF0A0A0A) else Color(0xFFFAFAF7)
    val textColor  = if (isGothMode) Color(0xFFE0E0E0) else Color(0xFF2A2A2A)
    val accentColor = if (isGothMode) Color(0xFF880808) else Color(0xFF6495ED)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 32.dp, vertical = 48.dp)
    ) {
        Text(
            text  = "A Letter",
            style = MaterialTheme.typography.displaySmall,
            color = accentColor
        )
        Spacer(Modifier.height(4.dp))
        HorizontalDivider(color = accentColor.copy(alpha = 0.3f), thickness = 1.dp)
        Spacer(Modifier.height(32.dp))

        Text(
            text  = if (isGothMode) GOTH_LETTER else CORNFLOWER_LETTER,
            style = letterStyle,
            color = textColor
        )

        Spacer(Modifier.height(48.dp))
        HorizontalDivider(color = accentColor.copy(alpha = 0.2f), thickness = 0.5.dp)
        Spacer(Modifier.height(16.dp))
        Text(
            text  = if (isGothMode) "🦇" else "🌸",
            fontSize = 28.sp
        )
    }
}
