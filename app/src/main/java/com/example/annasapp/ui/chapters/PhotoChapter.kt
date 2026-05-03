package com.example.annasapp.ui.chapters

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.foundation.background

@Composable
fun PhotoChapter(
    photoRes: Int,
    cornflowerTitle: String,
    cornflowerBody: String,
    gothTitle: String,
    gothBody: String,
    isGothMode: Boolean,
    minimalText: Boolean = false,
    modifier: Modifier = Modifier
) {
    val title = if (isGothMode) gothTitle else cornflowerTitle
    val body  = if (isGothMode) gothBody  else cornflowerBody

    Box(modifier = modifier.fillMaxSize()) {
        Image(
            painter      = painterResource(photoRes),
            contentDescription = null,
            modifier     = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            colorFilter  = if (isGothMode) {
                ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0.55f) })
            } else null
        )

        val overlayBrush = if (isGothMode) {
            Brush.verticalGradient(
                listOf(
                    Color(0x66000000),
                    Color.Transparent,
                    Color.Transparent,
                    Color(0xCC000000)
                )
            )
        } else {
            Brush.verticalGradient(
                listOf(
                    Color.Transparent,
                    Color.Transparent,
                    Color(0x99000000)
                )
            )
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(overlayBrush)
        )

        if (isGothMode) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            listOf(Color.Transparent, Color(0x55880808)),
                            radius = 900f
                        )
                    )
            )
        }

        if (minimalText) {
            Text(
                text      = title,
                style     = MaterialTheme.typography.headlineLarge,
                color     = Color.White,
                textAlign = TextAlign.Center,
                modifier  = Modifier
                    .align(Alignment.Center)
                    .padding(horizontal = 32.dp)
            )
        } else {
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 24.dp, end = 24.dp, bottom = 28.dp)
            ) {
                Text(
                    text  = title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White
                )
                if (body.isNotEmpty()) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text  = body,
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White.copy(alpha = 0.88f)
                    )
                }
            }
        }
    }
}
