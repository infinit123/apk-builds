package com.ios27.shell.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.ui.unit.IntOffset

object IosSprings {
    val SheetSpring = spring<Float>(
        dampingRatio = 0.82f,
        stiffness = 380f
    )

    val IconPressSpring = spring<Float>(
        dampingRatio = 0.65f,
        stiffness = 600f
    )

    val PagerSpring = spring<IntOffset>(
        dampingRatio = Spring.DampingRatioLowBouncy,
        stiffness = Spring.StiffnessMediumLow
    )
}
