package com.example.annasapp.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.annasapp.R
import com.example.annasapp.ui.theme.AppPalette
import kotlin.math.sin

/**
 * Rada the cornflower companion — a stylized dog who walks across the
 * bottom of the screen as the user scrolls. In goth mode a tiny bat
 * trails behind her.
 */
@Composable
fun RadaCompanion(
    scrollState: ScrollState,
    isGothMode: Boolean,
    modifier: Modifier = Modifier
) {
    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp
    val palette       = AppPalette.current

    val buffer        = 60f
    val totalPath     = screenWidthDp + buffer
    val movementSpeed = 0.5f

    // Walk-cycle wag: subtle continuous tilt.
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

    // ColorMatrix that shifts the cornflower-blue dog toward ember/wine in goth mode,
    // while keeping the dark eye + nose intact (they have very low RGB so the matrix
    // barely moves them).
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

    Box(
        modifier = modifier
            .size(width = 64.dp, height = 36.dp)
            .offset {
                val scroll   = scrollState.value
                val scrollDp = scroll.toDp().value

                val xOffsetDp = ((scrollDp * movementSpeed) % totalPath) - buffer
                val yOffsetDp = (sin(scroll / 36.0) * 3.0).toFloat()

                IntOffset(
                    x = xOffsetDp.dp.roundToPx(),
                    y = yOffsetDp.dp.roundToPx()
                )
            }
    ) {
        Image(
            painter            = painterResource(id = R.drawable.ic_rada),
            contentDescription = "Rada the cornflower companion",
            colorFilter        = gothFilter,
            modifier = Modifier
                .size(width = 48.dp, height = 36.dp)
                .align(Alignment.CenterStart)
                .graphicsLayer {
                    rotationZ = wag * 0.5f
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
    }
}

