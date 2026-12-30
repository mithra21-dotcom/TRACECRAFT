package com.tracecraft.app.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import com.tracecraft.app.ui.theme.TraceBlue

@Composable
fun TraceCraftMark(
    modifier: Modifier = Modifier,
    color: Color = TraceBlue,
) {
    Canvas(modifier = modifier) {
        val unit = size.minDimension
        val strokeWidth = unit * 0.085f
        val lensCenter = Offset(size.width * 0.42f, size.height * 0.40f)

        drawCircle(
            color = color,
            radius = unit * 0.27f,
            center = lensCenter,
            style = Stroke(width = strokeWidth),
        )
        drawCircle(
            color = color,
            radius = unit * 0.075f,
            center = lensCenter,
        )
        drawLine(
            color = color,
            start = Offset(size.width * 0.62f, size.height * 0.62f),
            end = Offset(size.width * 0.86f, size.height * 0.86f),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round,
        )
    }
}
