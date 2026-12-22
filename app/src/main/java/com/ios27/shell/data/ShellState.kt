package com.ios27.shell.data

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

enum class IconStyle { DEFAULT, DARK, CLEAR, TINTED }

class ShellState(context: Context) {
    private val prefs = context.getSharedPreferences("ios27_shell_prefs", Context.MODE_PRIVATE)

    var liquidGlassLevel by mutableFloatStateOf(prefs.getFloat("glass_level", 0.45f))
        private set

    var reduceTransparency by mutableStateOf(prefs.getBoolean("reduce_transparency", false))
        private set

    var iconStyle by mutableStateOf(
        IconStyle.valueOf(prefs.getString("icon_style", IconStyle.DEFAULT.name) ?: IconStyle.DEFAULT.name)
    )
        private set

    fun updateGlassLevel(value: Float) {
        liquidGlassLevel = value.coerceIn(0f, 1f)
        prefs.edit().putFloat("glass_level", liquidGlassLevel).apply()
    }

    fun toggleReduceTransparency(enabled: Boolean) {
        reduceTransparency = enabled
        prefs.edit().putBoolean("reduce_transparency", enabled).apply()
    }

    fun updateIconStyle(style: IconStyle) {
        iconStyle = style
        prefs.edit().putString("icon_style", style.name).apply()
    }
}
