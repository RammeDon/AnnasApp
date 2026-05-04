package com.example.annasapp.ui.theme

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Three soft shadow levels. Each is implemented as a stack of two layered
 * blurs (a wide ambient blur + a tight contact shadow) by [Modifier.softShadow].
 */
data class ShadowLevel(
    val ambientOffsetY: Dp,
    val ambientBlur: Dp,
    val ambientAlpha: Float,
    val contactOffsetY: Dp,
    val contactBlur: Dp,
    val contactAlpha: Float
)

object Elevation {
    val whisper = ShadowLevel(
        ambientOffsetY  = 2.dp,
        ambientBlur     = 8.dp,
        ambientAlpha    = 0.10f,
        contactOffsetY  = 1.dp,
        contactBlur     = 2.dp,
        contactAlpha    = 0.04f
    )

    val lift = ShadowLevel(
        ambientOffsetY  = 8.dp,
        ambientBlur     = 24.dp,
        ambientAlpha    = 0.14f,
        contactOffsetY  = 1.dp,
        contactBlur     = 2.dp,
        contactAlpha    = 0.06f
    )

    val float = ShadowLevel(
        ambientOffsetY  = 16.dp,
        ambientBlur     = 40.dp,
        ambientAlpha    = 0.18f,
        contactOffsetY  = 2.dp,
        contactBlur     = 4.dp,
        contactAlpha    = 0.08f
    )
}
