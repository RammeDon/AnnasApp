package com.example.annasapp.ui.motion

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring

/** Shared, named motion specs so every animation feels like the same hand. */
object Springs {
    /** Soft, organic — text reveals, page entry. */
    val gentle = spring<Float>(
        dampingRatio = Spring.DampingRatioLowBouncy,
        stiffness    = Spring.StiffnessMediumLow
    )

    /** Bouncy — Rada wag, sparkle scale, completion. */
    val bouncy = spring<Float>(
        dampingRatio = Spring.DampingRatioMediumBouncy,
        stiffness    = Spring.StiffnessLow
    )

    /** Snappy — taps, pressed states. */
    val snappy = spring<Float>(
        dampingRatio = Spring.DampingRatioNoBouncy,
        stiffness    = Spring.StiffnessMedium
    )
}
