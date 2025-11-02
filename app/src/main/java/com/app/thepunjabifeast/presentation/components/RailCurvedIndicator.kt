package com.app.thepunjabifeast.presentation.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.res.dimensionResource
import com.app.thepunjabifeast.R

@Composable
fun RailCurvedIndicator(
    modifier: Modifier = Modifier,
    selectedIndex: Int,
    itemHeight: Dp
) {
    val anim = rememberNavigationItemAnimations(false, 0, selectedIndex, dimensionResource(
        R.dimen.rail_container_height)
    )

    Box(
        modifier = modifier
            .fillMaxHeight()
            .width(22.dp)
    ) {
        Box(
            modifier = Modifier
                .offset(y = anim.offset)
                .size(width = 14.dp, height = itemHeight)
                .shadow(
                    elevation = 6.dp,
                    shape = curveShape(anim.waveShift),
                  //  shape = curveShapeMorph(waveShift),
                    clip = false, // keeps shadow outside
                    ambientColor = Color.Black.copy(alpha = 0.15f),
                    spotColor = Color.Black.copy(alpha = 0.15f)
                )
                .clip(curveShape(anim.waveShift))
                .background(MaterialTheme.colorScheme.primary)
        )
    }
}

fun curveShape(shift: Float = 0f): Shape = GenericShape { size, _ ->
    moveTo(0f, 0f) // Start left-top

    // Smooth wave across from left to right
    cubicTo(
        0f, size.height * 0.25f,       // control point 1
        size.width, size.height * 0.25f, // control point 2
        size.width, size.height * 0.5f   // midpoint (right-middle)
    )
    cubicTo(
        size.width, size.height * 0.75f, // control point 3
        0f, size.height * 0.75f,         // control point 4
        0f, size.height                  // end bottom-left
    )

    lineTo(0f, size.height)
    lineTo(0f, 0f)
    close()
}


fun curveShapeAnim(shift: Float = 0f): Shape = GenericShape { size, _ ->
    moveTo(0f, 0f)

    // shift factor makes the wave move dynamically
    val waveFactor = (shift % 1f) * size.height * 0.25f

    cubicTo(
        0f, size.height * 0.25f + waveFactor,
        size.width, size.height * 0.25f + waveFactor,
        size.width, size.height * 0.5f + waveFactor
    )
    cubicTo(
        size.width, size.height * 0.75f + waveFactor,
        0f, size.height * 0.75f + waveFactor,
        0f, size.height + waveFactor
    )

    lineTo(0f, size.height)
    lineTo(0f, 0f)
    close()
}

fun curveShapeMorph(morph: Float): Shape = GenericShape { size, _ ->
    moveTo(0f, 0f)

    // Morph factor smoothly changes curvature
    val topBend = size.height * (0.2f + 0.1f * morph)   // top control bend
    val bottomBend = size.height * (0.8f - 0.1f * morph) // bottom control bend

    cubicTo(
        0f, topBend,                // control point 1
        size.width, topBend,        // control point 2
        size.width, size.height / 2 // midpoint
    )
    cubicTo(
        size.width, bottomBend,     // control point 3
        0f, bottomBend,             // control point 4
        0f, size.height             // bottom-left
    )

    lineTo(0f, size.height)
    lineTo(0f, 0f)
    close()
}