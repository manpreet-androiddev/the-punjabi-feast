package com.app.thepunjabifeast.presentation.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.times

data class NavigationItemAnimations(
    val scale: Float,
    val alpha: Float,
    val progress: Float,
    val animatedOffset: Dp,
    val offset: Dp,
    val waveShift: Float
)

@Composable
fun rememberNavigationItemAnimations(
    isSelected: Boolean,
    itemIndex: Int,
    selectedIndex: Int,
    itemHeight: Dp
): NavigationItemAnimations {
    val transition = updateTransition(isSelected, label = "NavItemTransition")

    // Scale & alpha animation
    val scale by transition.animateFloat(
        label = "scaleAnim",
        transitionSpec = { tween(durationMillis = 600, easing = FastOutSlowInEasing) }
    ) { selected -> if (selected) 1f else 0f }

    val alpha by transition.animateFloat(
        label = "alphaAnim",
        transitionSpec = { tween(durationMillis = 600, easing = LinearOutSlowInEasing) }
    ) { selected -> if (selected) 1f else 0f }

    // Curve progress
    val progress by transition.animateFloat(
        label = "curveAnim",
        transitionSpec = { tween(durationMillis = 500, easing = LinearOutSlowInEasing) }
    ) { selected -> if (selected) 1f else 0f }

    // Offset animation
    val targetOffset = if (isSelected) itemIndex * 90.dp else selectedIndex * 90.dp
    val animatedOffset by animateDpAsState(
        targetValue = targetOffset,
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
        label = "indicatorOffset"
    )

    // Animate Y-offset of the indicator
    val offset by animateDpAsState(
        targetValue = itemHeight * selectedIndex,
        animationSpec = tween(durationMillis = 500, easing = FastOutSlowInEasing),
        label = "indicatorOffset"
    )

    // Animate the curve’s wave factor (0 → 1)
    val waveShift by animateFloatAsState(
        targetValue = selectedIndex.toFloat(),
        animationSpec = tween(durationMillis = 500, easing = FastOutSlowInEasing),
        label = "curveShift"
    )

    return NavigationItemAnimations(scale, alpha, progress, animatedOffset, offset, waveShift)
}