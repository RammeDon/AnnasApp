package com.example.annasapp.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Layered palette beyond Material3's slot model — every nuanced shade the
 * chapters reach for. Resolved per mode in [AnnasAppTheme].
 */
@Immutable
data class AppColors(
    val mode: Mode,

    val backgroundTop: Color,
    val backgroundBottom: Color,
    val surface: Color,
    val surfaceMuted: Color,

    val primary: Color,
    val primarySoft: Color,
    val primaryDeep: Color,

    val ink: Color,
    val inkSoft: Color,
    val inkMute: Color,

    val accentWarm: Color,
    val accentRose: Color,

    val divider: Color,
    val border: Color,
    val shadow: Color,
    val glass: Color
) {
    enum class Mode { Cornflower, Goth }

    val isGoth: Boolean get() = mode == Mode.Goth
}

private val CornflowerColors = AppColors(
    mode             = AppColors.Mode.Cornflower,
    backgroundTop    = SkyMist,
    backgroundBottom = PaperCream,
    surface          = Color(0xFFFFFFFF),
    surfaceMuted     = Color(0xFFF1F5FE),
    primary          = Cornflower,
    primarySoft      = CornflowerSoft,
    primaryDeep      = CornflowerDeep,
    ink              = Midnight,
    inkSoft          = Sapphire,
    inkMute          = Color(0xFF5A6586),
    accentWarm       = GoldLeaf,
    accentRose       = BlushPetal,
    divider          = Color(0xFFD9E2F5),
    border           = Cornflower.copy(alpha = 0.30f),
    shadow           = ShadowLavender,
    glass            = GlassWhite
)

private val GothColors = AppColors(
    mode             = AppColors.Mode.Goth,
    backgroundTop    = Obsidian,
    backgroundBottom = Velvet,
    surface          = Color(0xFF160B1A),
    surfaceMuted     = Color(0xFF221220),
    primary          = Ember,
    primarySoft      = SmokeRose,
    primaryDeep      = Wine,
    ink              = Bone,
    inkSoft          = Candle,
    inkMute          = Color(0xFFA89A92),
    accentWarm       = Candle,
    accentRose       = SmokeRose,
    divider          = Color(0xFF2C1A2A),
    border           = Candle.copy(alpha = 0.25f),
    shadow           = Color(0xFF000000),
    glass            = Velvet.copy(alpha = 0.70f)
)

internal fun appColorsFor(isGoth: Boolean): AppColors =
    if (isGoth) GothColors else CornflowerColors

val LocalAppColors = staticCompositionLocalOf { CornflowerColors }

/** Idiomatic accessor: `AppPalette.primary`, `AppPalette.glass`, etc. */
object AppPalette {
    val current: AppColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAppColors.current
}
