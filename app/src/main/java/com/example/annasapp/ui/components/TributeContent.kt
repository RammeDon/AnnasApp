package com.example.annasapp.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.annasapp.R
import com.example.annasapp.ui.motion.staggerReveal
import com.example.annasapp.ui.theme.AppPalette
import com.example.annasapp.ui.theme.EyebrowTextStyle
import com.example.annasapp.ui.theme.Spacing

/* -------------------------------------------------------------------------- */
/*  Hero — the cornflower bloom + the title                                   */
/* -------------------------------------------------------------------------- */

@Composable
private fun HeroBloom(isGothMode: Boolean) {
    val transition = rememberInfiniteTransition(label = "bloom-pulse")
    val scale by transition.animateFloat(
        initialValue  = 0.96f,
        targetValue   = 1.04f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 2200),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bloom-scale"
    )
    val swayDeg by transition.animateFloat(
        initialValue  = -1.5f,
        targetValue   = 1.5f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 6800),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bloom-sway"
    )

    val gothMatrix = if (isGothMode) ColorFilter.colorMatrix(
        androidx.compose.ui.graphics.ColorMatrix(
            floatArrayOf(
                0.85f, 0.20f, 0.10f, 0f, 0f,
                0.10f, 0.45f, 0.05f, 0f, 0f,
                0.10f, 0.10f, 0.30f, 0f, 0f,
                0f,    0f,    0f,    1f, 0f
            )
        )
    ) else null

    Image(
        painter            = painterResource(id = R.drawable.ic_cornflower),
        contentDescription = "Cornflower bloom",
        colorFilter        = gothMatrix,
        modifier = Modifier
            .size(168.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                rotationZ = swayDeg
            }
    )
}

@Composable
private fun HeroTitle(isGothMode: Boolean) {
    val palette = AppPalette.current

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text     = if (isGothMode) "ANNASFERATU" else "FOR ANNA",
            style    = EyebrowTextStyle.copy(color = palette.inkSoft),
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(Spacing.md))
        Text(
            text     = if (isGothMode) "Annasferatu" else "For Anna",
            style    = MaterialTheme.typography.displayLarge.copy(color = palette.ink),
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(Spacing.sm))
        // Soft accent rule
        Row(
            modifier              = Modifier.wrapContentWidth(),
            verticalAlignment     = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .height(1.dp)
                    .width(40.dp)
                    .clip(CircleShape)
                    .background(palette.accentWarm.copy(alpha = 0.55f))
            )
            Spacer(Modifier.width(Spacing.sm))
            Text(
                text     = if (isGothMode) "a tribute, by candle-light" else "a love letter, in bloom",
                style    = MaterialTheme.typography.bodyMedium.copy(color = palette.inkMute)
            )
            Spacer(Modifier.width(Spacing.sm))
            Box(
                modifier = Modifier
                    .height(1.dp)
                    .width(40.dp)
                    .clip(CircleShape)
                    .background(palette.accentWarm.copy(alpha = 0.55f))
            )
        }
    }
}

/* -------------------------------------------------------------------------- */
/*  Tribute section — eyebrow + glass card                                    */
/* -------------------------------------------------------------------------- */

@Composable
fun TributeSection(
    eyebrow: String,
    title: String,
    body: String,
    index: Int,
    isGothMode: Boolean,
    modifier: Modifier = Modifier,
    trailingEmblem: (@Composable () -> Unit)? = null
) {
    val palette = AppPalette.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .staggerReveal(index = index)
    ) {
        Text(
            text     = eyebrow.uppercase(),
            style    = EyebrowTextStyle.copy(color = palette.inkSoft),
            modifier = Modifier.padding(start = Spacing.sm)
        )
        Spacer(Modifier.height(Spacing.xs))

        GlassCard(
            modifier       = Modifier.fillMaxWidth(),
            contentPadding = Spacing.xl
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text  = title,
                    style = MaterialTheme.typography.headlineLarge.copy(color = palette.ink)
                )
                if (body.isNotEmpty()) {
                    Spacer(Modifier.height(Spacing.md))
                    if (trailingEmblem == null) {
                        Text(
                            text  = body,
                            style = MaterialTheme.typography.bodyLarge.copy(color = palette.inkMute)
                        )
                    } else {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text     = body,
                                style    = MaterialTheme.typography.bodyLarge.copy(color = palette.inkMute),
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(Modifier.width(Spacing.sm))
                            trailingEmblem()
                        }
                    }
                }
            }
        }
    }
}

/* -------------------------------------------------------------------------- */
/*  Sprig divider                                                             */
/* -------------------------------------------------------------------------- */

@Composable
private fun SprigDivider() {
    val palette = AppPalette.current
    Box(
        modifier         = Modifier.fillMaxWidth().padding(vertical = Spacing.lg),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter            = painterResource(id = R.drawable.ic_cornflower_sprig),
            contentDescription = null,
            tint               = palette.primary.copy(alpha = 0.55f),
            modifier           = Modifier.size(width = 120.dp, height = 24.dp)
        )
    }
}

/* -------------------------------------------------------------------------- */
/*  Main scrollable content                                                   */
/* -------------------------------------------------------------------------- */

@Composable
fun TributeContent(
    isGothMode: Boolean,
    scrollState: ScrollState,
    modifier: Modifier = Modifier
) {
    val palette = AppPalette.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(horizontal = Spacing.gutter, vertical = Spacing.xxl),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(Spacing.lg))
        HeroBloom(isGothMode = isGothMode)
        Spacer(Modifier.height(Spacing.xl))
        HeroTitle(isGothMode = isGothMode)

        Spacer(Modifier.height(Spacing.xxl))
        SprigDivider()

        TributeSection(
            eyebrow    = if (isGothMode) "I — In your gaze" else "I — In your gaze",
            title      = if (isGothMode) "The Void in Your Eyes" else "Your Pretty Eyes",
            body       = if (isGothMode)
                "The void in your eyes is mesmerizingly dark — every glance is a quiet eclipse."
            else
                "Your eyes are extremely pretty. They have a sparkle that's purely magical — the kind that catches light and keeps it.",
            index      = 0,
            isGothMode = isGothMode
        )

        Spacer(Modifier.height(Spacing.lg))

        TributeSection(
            eyebrow    = if (isGothMode) "II — In your sound" else "II — In your sound",
            title      = if (isGothMode) "A Haunted Smile" else "Your Smile & Laugh",
            body       = if (isGothMode)
                "A smile that could haunt my dreams, and a laugh that wakes the dead — I wouldn't sleep through either."
            else
                "Your smile is to die for, and your laugh is contagious. I keep finding excuses to make you do both.",
            index      = 1,
            isGothMode = isGothMode
        )

        Spacer(Modifier.height(Spacing.lg))

        TributeSection(
            eyebrow    = if (isGothMode) "III — In your presence" else "III — In your presence",
            title      = if (isGothMode) "The Intoxicating Darkness" else "The Look",
            body       = if (isGothMode)
                "A look that intoxicates the soul with darkness. I'd happily forget my own name."
            else
                "Your look is drunkening. There's something in it that makes the rest of the room go quiet.",
            index      = 2,
            isGothMode = isGothMode
        )

        Spacer(Modifier.height(Spacing.lg))

        TributeSection(
            eyebrow    = if (isGothMode) "IV — In your spirit" else "IV — In your spirit",
            title      = if (isGothMode) "A Soul of Unyielding Shadow" else "Strong Independent Woman",
            body       = "A strong independent woman with a character as beautiful as Ukraine.",
            index      = 3,
            isGothMode = isGothMode,
            trailingEmblem = {
                Image(
                    painter            = painterResource(id = R.drawable.ic_ukraine_emblem),
                    contentDescription = "Ukraine",
                    modifier           = Modifier.size(20.dp)
                )
            }
        )

        Spacer(Modifier.height(Spacing.xxl))
        SprigDivider()
        Spacer(Modifier.height(Spacing.xxxl))

        // Closing whisper
        Text(
            text      = if (isGothMode) "— eternally yours, in shadow." else "— yours, in bloom.",
            style     = MaterialTheme.typography.titleLarge.copy(color = palette.accentWarm),
            textAlign = TextAlign.Center,
            modifier  = Modifier.fillMaxWidth().staggerReveal(index = 4)
        )

        Spacer(Modifier.height(Spacing.xxxl))
    }
}
