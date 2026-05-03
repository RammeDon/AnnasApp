package com.example.annasapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val GothColorScheme = darkColorScheme(
    primary          = DarkBloodRed,
    onPrimary        = SilverGrey,
    secondary        = SilverGrey,
    onSecondary      = DeepBlack,
    background       = DeepBlack,
    onBackground     = SilverGrey,
    surface          = GothSurface,
    onSurface        = SilverGrey,
    surfaceVariant   = GothSurface,
    onSurfaceVariant = SilverGrey
)

private val CornflowerColorScheme = lightColorScheme(
    primary          = CornflowerBlue,
    onPrimary        = WarmWhite,
    secondary        = BlushPink,
    onSecondary      = DeepNavy,
    background       = SoftBlueWhite,
    onBackground     = DeepNavy,
    surface          = WarmWhite,
    onSurface        = DeepNavy,
    surfaceVariant   = SoftBlueWhite,
    onSurfaceVariant = DeepNavy
)

@Composable
fun AnnasAppTheme(
    isGothMode: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (isGothMode) GothColorScheme else CornflowerColorScheme,
        typography = Typography,
        content = content
    )
}
