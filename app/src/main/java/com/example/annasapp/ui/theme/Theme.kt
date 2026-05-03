package com.example.annasapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val GothColorScheme = darkColorScheme(
    primary = DarkBloodRed,
    background = DeepBlack,
    surface = DeepBlack,
    onPrimary = Color.White,
    onBackground = DarkBloodRed
)

private val CornflowerColorScheme = lightColorScheme(
    primary = CornflowerBlue,
    background = SoftBlueWhite,
    surface = Color.White,
    onPrimary = Color.White,
    onBackground = CornflowerBlue
)

@Composable
fun AnnasAppTheme(
    isGothMode: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (isGothMode) {
        GothColorScheme
    } else {
        CornflowerColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
