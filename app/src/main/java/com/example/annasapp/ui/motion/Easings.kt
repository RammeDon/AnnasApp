package com.example.annasapp.ui.motion

import androidx.compose.animation.core.CubicBezierEasing

/**
 * Named easings tuned for the Ghibli feel — camera-like ins, slow drifty
 * entrances, very slow exhale-on-arrival for the letter.
 */
object Easings {
    /** Symmetric soft in-out — camera moves, mode dissolves. */
    val softInOut = CubicBezierEasing(0.42f, 0.0f, 0.20f, 1.0f)

    /** Slow start, late acceleration, smooth stop — entrances drifting in. */
    val driftIn = CubicBezierEasing(0.16f, 1.0f, 0.30f, 1.0f)

    /** Long out — letter line reveal, last cinematic exhale. */
    val exhale = CubicBezierEasing(0.22f, 0.85f, 0.32f, 1.0f)

    /** Sharp anticipation — petal/ember bursts. */
    val pop = CubicBezierEasing(0.34f, 1.56f, 0.64f, 1.0f)
}
