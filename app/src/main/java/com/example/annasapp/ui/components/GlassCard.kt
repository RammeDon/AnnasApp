package com.example.annasapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.annasapp.ui.theme.AppPalette
import com.example.annasapp.ui.theme.AppShapes
import com.example.annasapp.ui.theme.Elevation
import com.example.annasapp.ui.theme.ShadowLevel
import com.example.annasapp.ui.theme.softShadow

/**
 * Frosted-glass surface used for tribute sections, the letter container,
 * the toggle pill, etc. Uses a layered soft shadow + 1dp tinted border +
 * a faint top-left highlight gradient that reads as glass.
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = AppShapes.lg,
    contentPadding: Dp = 20.dp,
    elevation: ShadowLevel = Elevation.lift,
    showSheen: Boolean = true,
    content: @Composable () -> Unit
) {
    val palette = AppPalette.current

    Box(
        modifier = modifier
            .softShadow(level = elevation, shape = shape, color = palette.shadow)
            .clip(shape)
            .background(palette.glass)
            .drawBehind {
                if (showSheen) {
                    val brush = Brush.linearGradient(
                        colors = listOf(
                            palette.primarySoft.copy(alpha = if (palette.isGoth) 0.10f else 0.18f),
                            palette.primarySoft.copy(alpha = 0.0f)
                        ),
                        start = Offset(0f, 0f),
                        end   = Offset(size.width * 0.7f, size.height * 0.7f)
                    )
                    drawRect(brush = brush, size = Size(size.width, size.height))
                }
            }
            .border(width = 1.dp, color = palette.border, shape = shape)
            .padding(contentPadding)
    ) {
        content()
    }
}
