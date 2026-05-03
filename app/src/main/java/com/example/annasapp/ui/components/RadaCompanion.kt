package com.example.annasapp.ui.components

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.sin

@Composable
fun RadaCompanion(
    scrollState: ScrollState,
    isGothMode: Boolean,
    modifier: Modifier = Modifier
) {
    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp
    
    // Animation Constants:
    // We want Rada to walk across the screen. 
    // Modulo by screenWidth + some buffer (so she walks off-screen before looping).
    val buffer = 50f
    val totalPath = screenWidthDp + buffer
    val movementSpeed = 0.5f // Adjust this for faster/slower walking
    
    Text(
        text = if (isGothMode) "🐕🦇" else "🐕",
        fontSize = 32.sp,
        modifier = modifier.offset {
            val scroll = scrollState.value
            
            // Convert scroll pixels to dp to have a consistent movement scale
            val scrollDp = scroll.toDp().value
            
            val xOffsetDp = ((scrollDp * movementSpeed) % totalPath) - buffer
            
            // Smoother walking animation by oscillating Y offset with a sine wave
            val yOffsetDp = (sin(scroll / 40.0) * 4).toFloat()

            IntOffset(
                x = xOffsetDp.dp.roundToPx(),
                y = yOffsetDp.dp.roundToPx()
            )
        }
    )
}
