package com.example.annasapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

private val CornflowerColorScheme = lightColorScheme(
    primary            = Cornflower,
    onPrimary          = Color.White,
    primaryContainer   = SkyMist,
    onPrimaryContainer = Sapphire,
    secondary          = CornflowerSoft,
    onSecondary        = Midnight,
    tertiary           = GoldLeaf,
    onTertiary         = Color.White,
    background         = PaperCream,
    onBackground       = Midnight,
    surface            = Color.White,
    onSurface          = Midnight,
    surfaceVariant     = Color(0xFFF1F5FE),
    onSurfaceVariant   = Sapphire,
    outline            = Cornflower.copy(alpha = 0.30f),
    outlineVariant     = Color(0xFFD9E2F5),
    error              = Color(0xFFA8434F)
)

private val GothColorScheme = darkColorScheme(
    primary            = Ember,
    onPrimary          = Bone,
    primaryContainer   = Wine,
    onPrimaryContainer = Bone,
    secondary          = SmokeRose,
    onSecondary        = Bone,
    tertiary           = Candle,
    onTertiary         = Obsidian,
    background         = Obsidian,
    onBackground       = Bone,
    surface            = Color(0xFF160B1A),
    onSurface          = Bone,
    surfaceVariant     = Color(0xFF221220),
    onSurfaceVariant   = Candle,
    outline            = Candle.copy(alpha = 0.25f),
    outlineVariant     = Color(0xFF2C1A2A),
    error              = Color(0xFFD17481)
)

@Composable
fun AnnasAppTheme(
    isGothMode: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (isGothMode) GothColorScheme else CornflowerColorScheme
    val appColors   = appColorsFor(isGothMode)

    CompositionLocalProvider(LocalAppColors provides appColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography  = Typography,
            shapes      = MaterialShapes,
            content     = content
        )
    }
}
