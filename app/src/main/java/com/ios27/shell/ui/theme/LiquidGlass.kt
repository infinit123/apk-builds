package com.ios27.shell.ui.theme

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

fun Modifier.liquidGlassSurface(
    glassLevel: Float,
    reduceTransparency: Boolean,
    cornerRadius: Dp = 28.dp
): Modifier {
    val shape = RoundedCornerShape(cornerRadius)

    val tintAlpha = if (reduceTransparency) 0.90f else (0.12f + glassLevel * 0.48f)
    val borderAlpha = if (reduceTransparency) 0.18f else (0.35f + (1f - glassLevel) * 0.25f)

    val baseBrush = Brush.verticalGradient(
        colors = listOf(
            Color.White.copy(alpha = tintAlpha * 0.55f),
            Color(0xFF1A1C22).copy(alpha = tintAlpha)
        )
    )

    val specularBorder = Brush.linearGradient(
        colors = listOf(
            Color.White.copy(alpha = borderAlpha),
            Color.White.copy(alpha = borderAlpha * 0.2f),
            Color.Black.copy(alpha = 0.25f)
        )
    )

    return this
        .clip(shape)
        .background(baseBrush, shape)
        .border(width = 0.85.dp, brush = specularBorder, shape = shape)
}

fun Modifier.iosBackdropBlur(
    glassLevel: Float,
    reduceTransparency: Boolean,
    active: Boolean = true
): Modifier {
    if (!active || reduceTransparency || Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return this
    val radiusPx = (16f + glassLevel * 26f).coerceIn(8f, 45f)
    return this.graphicsLayer {
        renderEffect = RenderEffect.createBlurEffect(
            radiusPx,
            radiusPx,
            Shader.TileMode.CLAMP
        ).asComposeRenderEffect()
    }
}
