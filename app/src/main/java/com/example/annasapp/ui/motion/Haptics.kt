package com.example.annasapp.ui.motion

import android.os.Build
import android.view.HapticFeedbackConstants
import android.view.View
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalView

/**
 * Named haptic beats so chapters can fire intent ("the letter just arrived")
 * rather than constants. Constants picked per API level — graceful no-op when
 * the device or API level lacks the right primitive.
 */
interface RomanceHaptics {
    fun chapterSettle()
    fun quizCorrect()
    fun quizWrong()
    fun petalBurst()
    fun letterArrived()
    fun easterEgg()
    fun tapAck()
}

private class RomanceHapticsImpl(private val view: View) : RomanceHaptics {
    private fun perform(constant: Int) {
        runCatching { view.performHapticFeedback(constant) }
    }

    override fun chapterSettle() {
        perform(HapticFeedbackConstants.CLOCK_TICK)
    }

    override fun quizCorrect() {
        if (Build.VERSION.SDK_INT >= 30) perform(HapticFeedbackConstants.CONFIRM)
        else perform(HapticFeedbackConstants.VIRTUAL_KEY)
    }

    override fun quizWrong() {
        if (Build.VERSION.SDK_INT >= 30) perform(HapticFeedbackConstants.REJECT)
        else perform(HapticFeedbackConstants.LONG_PRESS)
    }

    override fun petalBurst() {
        perform(HapticFeedbackConstants.CLOCK_TICK)
    }

    override fun letterArrived() {
        perform(HapticFeedbackConstants.LONG_PRESS)
    }

    override fun easterEgg() {
        if (Build.VERSION.SDK_INT >= 30) perform(HapticFeedbackConstants.CONFIRM)
        else perform(HapticFeedbackConstants.LONG_PRESS)
    }

    override fun tapAck() {
        perform(HapticFeedbackConstants.VIRTUAL_KEY)
    }
}

private object NoOpRomanceHaptics : RomanceHaptics {
    override fun chapterSettle() = Unit
    override fun quizCorrect() = Unit
    override fun quizWrong() = Unit
    override fun petalBurst() = Unit
    override fun letterArrived() = Unit
    override fun easterEgg() = Unit
    override fun tapAck() = Unit
}

val LocalRomanceHaptics = compositionLocalOf<RomanceHaptics> { NoOpRomanceHaptics }

object Haptics {
    @Composable
    @ReadOnlyComposable
    fun current(): RomanceHaptics = LocalRomanceHaptics.current
}

@Composable
fun rememberRomanceHaptics(): RomanceHaptics {
    val view = LocalView.current
    return remember(view) { RomanceHapticsImpl(view) }
}
