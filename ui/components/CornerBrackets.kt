package com.devnotebook.milspec.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp

@Composable
fun CornerBrackets(
    modifier: Modifier = Modifier,
    color: Color = Color(0xFFE8C547),
    length: androidx.compose.ui.unit.Dp = 10.dp,
    thickness: Float = 2f,
    content: @Composable () -> Unit
) {
    Box(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val L = length.toPx()
            // top-left
            drawLine(color, Offset(0f, 0f), Offset(L, 0f), thickness, StrokeCap.Square)
            drawLine(color, Offset(0f, 0f), Offset(0f, L), thickness, StrokeCap.Square)
            // top-right
            drawLine(color, Offset(size.width - L, 0f), Offset(size.width, 0f), thickness, StrokeCap.Square)
            drawLine(color, Offset(size.width, 0f), Offset(size.width, L), thickness, StrokeCap.Square)
            // bottom-left
            drawLine(color, Offset(0f, size.height - L), Offset(0f, size.height), thickness, StrokeCap.Square)
            drawLine(color, Offset(0f, size.height), Offset(L, size.height), thickness, StrokeCap.Square)
            // bottom-right
            drawLine(color, Offset(size.width - L, size.height), Offset(size.width, size.height), thickness, StrokeCap.Square)
            drawLine(color, Offset(size.width, size.height - L), Offset(size.width, size.height), thickness, StrokeCap.Square)
        }
        Box(modifier = Modifier.padding(8.dp)) { content() }
    }
}
