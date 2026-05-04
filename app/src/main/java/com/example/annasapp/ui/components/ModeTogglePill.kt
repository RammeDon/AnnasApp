package com.example.annasapp.ui.components

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalIndication
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.annasapp.R
import com.example.annasapp.ui.theme.AppPalette
import com.example.annasapp.ui.theme.Elevation
import com.example.annasapp.ui.theme.softShadow

/**
 * Custom 44dp pill that crossfades + rotates between sun and moon
 * vectors when toggled. Replaces the stock Material IconButton with the
 * default `LightMode`/`Nightlight` icons.
 */
@Composable
fun ModeTogglePill(
    isGothMode: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = AppPalette.current

    val rotation by animateFloatAsState(
        targetValue   = if (isGothMode) 180f else 0f,
        animationSpec = tween(durationMillis = 420),
        label         = "mode-rotation"
    )

    val interaction = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .size(44.dp)
            .softShadow(level = Elevation.whisper, shape = CircleShape, color = palette.shadow)
            .clip(CircleShape)
            .background(palette.glass)
            .border(width = 1.dp, color = palette.border, shape = CircleShape)
            .clickable(
                interactionSource = interaction,
                indication        = LocalIndication.current,
                onClick           = onToggle
            )
            .padding(10.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(modifier = Modifier.graphicsLayer { rotationZ = rotation }) {
            Crossfade(
                targetState   = isGothMode,
                animationSpec = tween(durationMillis = 320),
                label         = "mode-crossfade"
            ) { goth ->
                Icon(
                    painter            = painterResource(
                        id = if (goth) R.drawable.ic_moon_crescent else R.drawable.ic_sun_dawn
                    ),
                    contentDescription = "Toggle theme",
                    tint               = palette.inkSoft,
                    modifier           = Modifier.size(20.dp)
                )
            }
        }
    }
}
