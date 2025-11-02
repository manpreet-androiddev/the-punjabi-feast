package com.app.thepunjabifeast.presentation.components

import androidx.compose.foundation.shape.GenericShape
import androidx.compose.ui.graphics.Shape

fun navBarCurveShape(): Shape = GenericShape { size, _ ->
    moveTo(0f, 0f) // Start left-top

    // Top edge - straight line
    lineTo(size.width, 0f)

    // Smooth wave from top to bottom
    cubicTo(
        size.width * 0.75f, 0f,          // control point 1 (near top-right)
        size.width * 0.75f, size.height, // control point 2 (near bottom-right)
        size.width * 0.5f, size.height   // midpoint (bottom-center)
    )
    cubicTo(
        size.width * 0.25f, size.height, // control point 3 (near bottom-left)
        size.width * 0.25f, 0f,          // control point 4 (near top-left)
        0f, 0f                           // end top-left
    )

    close()
}

// to animate top to bottom
fun navBarCurveShapeMove(progress: Float): Shape = GenericShape { size, _ ->
    moveTo(0f, 0f) // Start left-top

    lineTo(size.width, 0f)

    // Animate control points based on progress
    val controlY = size.height * progress

    cubicTo(
        size.width * 0.75f, 0f,
        size.width * 0.75f, controlY,
        size.width * 0.5f, controlY
    )
    cubicTo(
        size.width * 0.25f, controlY,
        size.width * 0.25f, 0f,
        0f, 0f
    )

    close()
}