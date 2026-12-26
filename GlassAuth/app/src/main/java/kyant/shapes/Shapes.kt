/*
 * Minimal shape shim for the vendored Kyant0/AndroidLiquidGlass backdrop library.
 * Upstream uses io.github.kyant0:shapes; only Capsule / RoundedRectangularShape /
 * RoundedRectangle / Rectangle are needed here, so they are re-implemented locally.
 * Apache License 2.0 - see LICENSE-BACKDROP.txt
 */
package com.kyant.shapes

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import kotlin.math.min

class Corners(
    val topLeft: Float,
    val topRight: Float,
    val bottomRight: Float,
    val bottomLeft: Float
)

interface RoundedRectangularShape {
    fun corners(size: Size, layoutDirection: LayoutDirection, density: Density): Corners
}

class Capsule : RoundedRectangularShape, Shape {

    private fun radius(size: Size) = min(size.width, size.height) / 2f

    override fun corners(size: Size, layoutDirection: LayoutDirection, density: Density): Corners {
        val r = radius(size)
        return Corners(r, r, r, r)
    }

    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        return Outline.Rounded(
            RoundRect(
                left = 0f, top = 0f, right = size.width, bottom = size.height,
                cornerRadius = CornerRadius(radius(size))
            )
        )
    }
}

class RoundedRectangle(
    private val cornerRadius: Float = 0f
) : RoundedRectangularShape, Shape {

    private fun radius(size: Size) = min(cornerRadius, min(size.width, size.height) / 2f)

    override fun corners(size: Size, layoutDirection: LayoutDirection, density: Density): Corners {
        val r = radius(size)
        return Corners(r, r, r, r)
    }

    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        return Outline.Rounded(
            RoundRect(
                left = 0f, top = 0f, right = size.width, bottom = size.height,
                cornerRadius = CornerRadius(radius(size))
            )
        )
    }
}

class Rectangle : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        return Outline.Rectangle(androidx.compose.ui.geometry.Rect(0f, 0f, size.width, size.height))
    }
}
