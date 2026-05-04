package com.example.annasapp.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.annasapp.ui.theme.AppPalette
import com.example.annasapp.ui.theme.Elevation
import com.example.annasapp.ui.theme.softShadow

/** Small circular surface containing a tinted vector icon — replaces emoji at usage sites. */
@Composable
fun IconBadge(
    @DrawableRes iconRes: Int,
    modifier: Modifier = Modifier,
    size: Dp = 36.dp,
    iconSize: Dp = 20.dp,
    tint: Color? = null,
    contentDescription: String? = null
) {
    val palette = AppPalette.current
    val resolvedTint = tint ?: palette.primary

    Box(
        modifier = modifier
            .size(size)
            .softShadow(level = Elevation.whisper, shape = CircleShape, color = palette.shadow)
            .clip(CircleShape)
            .background(palette.glass)
            .border(width = 1.dp, color = palette.border, shape = CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter            = painterResource(id = iconRes),
            contentDescription = contentDescription,
            tint               = resolvedTint,
            modifier           = Modifier.size(iconSize).padding(0.dp)
        )
    }
}
