package com.example.annasapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.annasapp.R

// ============================================================================
// FONT FAMILIES — variable Fraunces (display) + variable Inter (UI/body)
// ============================================================================

@OptIn(ExperimentalTextApi::class)
private fun fraunces(weight: Int, italic: Boolean = false) = Font(
    resId             = if (italic) R.font.fraunces_italic else R.font.fraunces,
    weight            = FontWeight(weight),
    style             = if (italic) FontStyle.Italic else FontStyle.Normal,
    variationSettings = FontVariation.Settings(FontVariation.weight(weight))
)

@OptIn(ExperimentalTextApi::class)
private fun inter(weight: Int) = Font(
    resId             = R.font.inter,
    weight            = FontWeight(weight),
    variationSettings = FontVariation.Settings(FontVariation.weight(weight))
)

val Fraunces = FontFamily(
    fraunces(400),
    fraunces(500),
    fraunces(600),
    fraunces(700),
    fraunces(400, italic = true),
    fraunces(500, italic = true),
    fraunces(600, italic = true)
)

val Inter = FontFamily(
    inter(400),
    inter(500),
    inter(600),
    inter(700)
)

// ============================================================================
// TYPE SCALE
// ============================================================================

val Typography = Typography(
    displayLarge = TextStyle(
        fontFamily    = Fraunces,
        fontWeight    = FontWeight.SemiBold,
        fontSize      = 56.sp,
        lineHeight    = 60.sp,
        letterSpacing = (-1.5).sp
    ),
    displayMedium = TextStyle(
        fontFamily    = Fraunces,
        fontWeight    = FontWeight.Medium,
        fontStyle     = FontStyle.Italic,
        fontSize      = 40.sp,
        lineHeight    = 48.sp,
        letterSpacing = (-0.5).sp
    ),
    displaySmall = TextStyle(
        fontFamily    = Fraunces,
        fontWeight    = FontWeight.Medium,
        fontSize      = 32.sp,
        lineHeight    = 40.sp,
        letterSpacing = (-0.25).sp
    ),
    headlineLarge = TextStyle(
        fontFamily    = Fraunces,
        fontWeight    = FontWeight.Medium,
        fontSize      = 28.sp,
        lineHeight    = 36.sp
    ),
    headlineMedium = TextStyle(
        fontFamily    = Fraunces,
        fontWeight    = FontWeight.Medium,
        fontSize      = 24.sp,
        lineHeight    = 32.sp
    ),
    headlineSmall = TextStyle(
        fontFamily    = Fraunces,
        fontWeight    = FontWeight.Medium,
        fontSize      = 22.sp,
        lineHeight    = 30.sp
    ),
    titleLarge = TextStyle(
        fontFamily    = Fraunces,
        fontWeight    = FontWeight.SemiBold,
        fontStyle     = FontStyle.Italic,
        fontSize      = 22.sp,
        lineHeight    = 28.sp
    ),
    titleMedium = TextStyle(
        fontFamily    = Inter,
        fontWeight    = FontWeight.SemiBold,
        fontSize      = 16.sp,
        lineHeight    = 22.sp,
        letterSpacing = 0.4.sp
    ),
    titleSmall = TextStyle(
        fontFamily    = Inter,
        fontWeight    = FontWeight.Medium,
        fontSize      = 14.sp,
        lineHeight    = 20.sp,
        letterSpacing = 0.2.sp
    ),
    bodyLarge = TextStyle(
        fontFamily    = Inter,
        fontWeight    = FontWeight.Normal,
        fontSize      = 16.sp,
        lineHeight    = 26.sp,
        letterSpacing = 0.1.sp
    ),
    bodyMedium = TextStyle(
        fontFamily    = Inter,
        fontWeight    = FontWeight.Normal,
        fontSize      = 14.sp,
        lineHeight    = 22.sp,
        letterSpacing = 0.15.sp
    ),
    labelLarge = TextStyle(
        fontFamily    = Inter,
        fontWeight    = FontWeight.Medium,
        fontSize      = 13.sp,
        lineHeight    = 18.sp,
        letterSpacing = 0.4.sp
    ),
    labelSmall = TextStyle(
        fontFamily    = Inter,
        fontWeight    = FontWeight.Medium,
        fontSize      = 11.sp,
        lineHeight    = 16.sp,
        letterSpacing = 1.2.sp
    )
)

/** Bespoke style for the love letter / longer-form italic body. */
val LetterTextStyle = TextStyle(
    fontFamily    = Fraunces,
    fontWeight    = FontWeight.Normal,
    fontStyle     = FontStyle.Italic,
    fontSize      = 19.sp,
    lineHeight    = 32.sp,
    letterSpacing = 0.3.sp
)

/** Eyebrow / chapter label style — small, tracked, uppercase. */
val EyebrowTextStyle = TextStyle(
    fontFamily    = Inter,
    fontWeight    = FontWeight.Medium,
    fontSize      = 11.sp,
    lineHeight    = 16.sp,
    letterSpacing = 2.0.sp
)
