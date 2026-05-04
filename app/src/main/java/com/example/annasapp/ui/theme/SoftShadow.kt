package com.example.annasapp.ui.theme

import android.graphics.BlurMaskFilter
import android.graphics.Paint as AndroidPaint
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb

/**
 * Soft, layered drop shadow that blurs naturally on every API >= 26 by
 * routing through Android's BlurMaskFilter directly (the built-in Compose
 * `shadow()` modifier produces a much harder edge).
 */
fun Modifier.softShadow(
    level: ShadowLevel,
    shape: Shape = RoundedCornerShape(20f),
    color: Color = Color(0xFF1A1F4A)
): Modifier = drawBehind {
    val ambient = color.copy(alpha = level.ambientAlpha).toArgb()
    val contact = color.copy(alpha = level.contactAlpha).toArgb()

    drawShadowLayer(
        shape   = shape,
        argb    = ambient,
        offsetY = level.ambientOffsetY.toPx(),
        blur    = level.ambientBlur.toPx()
    )
    drawShadowLayer(
        shape   = shape,
        argb    = contact,
        offsetY = level.contactOffsetY.toPx(),
        blur    = level.contactBlur.toPx()
    )
}

private fun DrawScope.drawShadowLayer(
    shape: Shape,
    argb: Int,
    offsetY: Float,
    blur: Float
) {
    if (blur <= 0f) return

    val outline = shape.createOutline(size, layoutDirection, this)
    val paint = AndroidPaint().apply {
        this.color   = argb
        this.isAntiAlias = true
        this.maskFilter  = BlurMaskFilter(blur, BlurMaskFilter.Blur.NORMAL)
    }

    drawIntoCanvas { canvas ->
        val native = canvas.nativeCanvas
        native.save()
        native.translate(0f, offsetY)

        when (val o = outline) {
            is Outline.Rectangle -> {
                val r = o.rect
                native.drawRect(r.left, r.top, r.right, r.bottom, paint)
            }
            is Outline.Rounded -> {
                val rr = o.roundRect
                native.drawRoundRect(
                    rr.left,
                    rr.top,
                    rr.right,
                    rr.bottom,
                    rr.topLeftCornerRadius.x,
                    rr.topLeftCornerRadius.y,
                    paint
                )
            }
            is Outline.Generic -> {
                native.drawPath(o.path.asAndroidPath(), paint)
            }
        }

        native.restore()
    }
}
