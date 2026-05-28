package com.example.annasapp.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.annasapp.ui.motion.ParticleDrawer
import com.example.annasapp.ui.motion.ParticleField
import com.example.annasapp.ui.motion.ParticleSpec
import com.example.annasapp.ui.theme.AppPalette

/**
 * Mode-aware ambient particles. Cornflower → drifting petals. Goth →
 * drifting embers + dust motes. Lives inside [AppBackground] so every
 * chapter inherits the layer without per-chapter wiring.
 */
@Composable
fun AmbientLayer(modifier: Modifier = Modifier) {
    val palette = AppPalette.current
    if (palette.isGoth) {
        val emberSpec = remember(palette) {
            ParticleSpec(
                drawer            = ParticleDrawer.Ember,
                colors            = listOf(palette.accentWarm, palette.primary, palette.primarySoft),
                maxCount          = 14,
                spawnRatePerSec   = 1.8f,
                windX             = 0.005f,
                gravityY          = 0f,
                lifetimeMsMin     = 7_000L,
                lifetimeMsMax     = 12_000L,
                sizeDpMin         = 4f,
                sizeDpMax         = 9f,
                alphaMin          = 0.35f,
                alphaMax          = 0.75f,
                originYMin        = 1.02f,
                originYMax        = 1.10f,
                velocityYMin      = -0.05f,
                velocityYMax      = -0.018f,
                velocityXMin      = -0.012f,
                velocityXMax      = 0.012f,
                rotationSpeedMin  = -10f,
                rotationSpeedMax  = 10f
            )
        }
        val moteSpec = remember(palette) {
            ParticleSpec(
                drawer            = ParticleDrawer.DustMote,
                colors            = listOf(palette.inkSoft, palette.accentRose, palette.inkMute),
                maxCount          = 10,
                spawnRatePerSec   = 1.0f,
                lifetimeMsMin     = 10_000L,
                lifetimeMsMax     = 16_000L,
                sizeDpMin         = 3f,
                sizeDpMax         = 6f,
                alphaMin          = 0.20f,
                alphaMax          = 0.55f,
                originYMin        = -0.05f,
                originYMax        = 1.05f,
                velocityYMin      = -0.012f,
                velocityYMax      = 0.012f,
                velocityXMin      = -0.008f,
                velocityXMax      = 0.008f
            )
        }
        Box(modifier = modifier.fillMaxSize()) {
            ParticleField(spec = moteSpec, modifier = Modifier.fillMaxSize())
            ParticleField(spec = emberSpec, modifier = Modifier.fillMaxSize())
        }
    } else {
        val petalSpec = remember(palette) {
            ParticleSpec(
                drawer            = ParticleDrawer.Petal,
                colors            = listOf(
                    palette.primarySoft,
                    palette.primary,
                    palette.accentRose,
                    palette.accentWarm
                ),
                maxCount          = 14,
                spawnRatePerSec   = 1.4f,
                windX             = 0.004f,
                gravityY          = 0.0f,
                lifetimeMsMin     = 9_000L,
                lifetimeMsMax     = 16_000L,
                sizeDpMin         = 8f,
                sizeDpMax         = 14f,
                alphaMin          = 0.30f,
                alphaMax          = 0.65f,
                originYMin        = 1.02f,
                originYMax        = 1.12f,
                velocityYMin      = -0.045f,
                velocityYMax      = -0.018f,
                velocityXMin      = -0.018f,
                velocityXMax      = 0.018f,
                rotationSpeedMin  = -40f,
                rotationSpeedMax  = 40f
            )
        }
        ParticleField(spec = petalSpec, modifier = modifier.fillMaxSize())
    }
}
