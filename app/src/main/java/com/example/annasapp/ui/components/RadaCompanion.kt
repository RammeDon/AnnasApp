package com.example.annasapp.ui.components

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.annasapp.R
import kotlinx.coroutines.delay

@Composable
fun RadaCompanion(
    isGothMode: Boolean,
    onWoof: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showFrame1 by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(400)
            showFrame1 = !showFrame1
        }
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .clip(CircleShape)
                .clickable { onWoof() }
        ) {
            Crossfade(
                targetState = showFrame1,
                animationSpec = tween(200),
                label = "rada_flip"
            ) { frame1 ->
                Image(
                    painter = painterResource(if (frame1) R.drawable.rada_1 else R.drawable.rada_2),
                    contentDescription = "Rada",
                    modifier = Modifier.matchParentSize(),
                    contentScale = ContentScale.Crop
                )
            }
            if (isGothMode) {
                Text(
                    text = "🦇",
                    fontSize = 14.sp,
                    modifier = Modifier.align(Alignment.TopEnd)
                )
            }
        }
        Text(
            text = if (isGothMode) "tap the demon dog 🦇" else "tap Rada 🐾",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f),
            modifier = Modifier.padding(start = 10.dp)
        )
    }
}
