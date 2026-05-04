package com.example.annasapp.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

object AppShapes {
    val xs   = RoundedCornerShape(8.dp)
    val sm   = RoundedCornerShape(12.dp)
    val md   = RoundedCornerShape(20.dp)
    val lg   = RoundedCornerShape(28.dp)
    val xl   = RoundedCornerShape(36.dp)
    val pill = RoundedCornerShape(999.dp)
}

/** Wired into MaterialTheme so any Material3 component picks up softer corners. */
val MaterialShapes = Shapes(
    extraSmall = AppShapes.xs,
    small      = AppShapes.sm,
    medium     = AppShapes.md,
    large      = AppShapes.lg,
    extraLarge = AppShapes.xl
)
