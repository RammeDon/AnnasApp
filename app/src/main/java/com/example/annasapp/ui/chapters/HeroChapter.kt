package com.example.annasapp.ui.chapters

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.annasapp.R
import kotlinx.coroutines.delay
import java.time.LocalDateTime
import java.time.Month
import java.time.temporal.ChronoUnit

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

@Composable
fun HeroChapter(isGothMode: Boolean, modifier: Modifier = Modifier) {
    var counter by remember { mutableLongStateOf(System.currentTimeMillis()) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            counter = System.currentTimeMillis()
        }
    }

    val cs = remember(counter) { computeCounter() }

    val infiniteTransition = rememberInfiniteTransition(label = "cornflower_pulse")
    val cornflowerScale by infiniteTransition.animateFloat(
        initialValue = 0.93f,
        targetValue  = 1.07f,
        animationSpec = infiniteRepeatable(
            animation   = tween(1600),
            repeatMode  = RepeatMode.Reverse
        ),
        label = "scale"
    )

    val background = if (isGothMode) {
        Brush.verticalGradient(listOf(Color(0xFF0A0A0A), Color(0xFF1A0A0A)))
    } else {
        Brush.verticalGradient(listOf(Color(0xFFE8F0FF), Color(0xFFFAFAF7)))
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(background),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(32.dp)
        ) {
            if (!isGothMode) {
                Image(
                    painter = painterResource(R.drawable.ic_cornflower),
                    contentDescription = "Cornflower",
                    modifier = Modifier
                        .size(100.dp)
                        .scale(cornflowerScale)
                )
                Spacer(Modifier.height(24.dp))
            } else {
                Text("🧛", fontSize = 64.sp)
                Spacer(Modifier.height(16.dp))
            }

            Text(
                text = if (isGothMode) "Annasferatu" else "For Anna",
                style = MaterialTheme.typography.displaySmall,
                color = if (isGothMode) Color(0xFF880808) else Color(0xFF1A1A2E),
                textAlign = TextAlign.Center
            )

            Text(
                text = if (isGothMode) "Mrs. Knowledge of Darkness" else "Mrs. Knowledge",
                style = MaterialTheme.typography.titleLarge,
                color = if (isGothMode) Color(0xFF888888) else Color(0xFF6495ED),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(40.dp))

            Text(
                text = "${cs.days}",
                style = MaterialTheme.typography.displaySmall,
                color = if (isGothMode) Color(0xFF880808) else Color(0xFF6495ED),
                textAlign = TextAlign.Center
            )
            Text(
                text = "days",
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 3.sp),
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "%02d hrs · %02d min · %02d sec".format(cs.hours, cs.minutes, cs.seconds),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = if (isGothMode) "since you cursed me. still not complaining."
                       else "and I'd do it all again.",
                style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f),
                textAlign = TextAlign.Center
            )
        }
    }
}
