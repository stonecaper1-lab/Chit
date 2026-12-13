package io.github.stonecaper1lab.chit.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.scale

/** The Chit launcher icon drawn in code, so the About and lock screens match it exactly. */
@Composable
fun AppMark(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val s = size.minDimension
        drawRoundRect(
            brush = Brush.linearGradient(
                colors = listOf(Color(0xFF0B7A55), Color(0xFF1FA37A), Color(0xFF6FD6B0)),
                start = Offset.Zero,
                end = Offset(s, s),
            ),
            size = Size(s, s),
            cornerRadius = CornerRadius(s * 0.28f),
        )
        // Draw the note in the 108-unit space of the adaptive-icon foreground.
        scale(scale = s / 108f, pivot = Offset.Zero) {
            val body = Path().apply {
                moveTo(36f, 28f)
                lineTo(72f, 28f)
                quadTo(80f, 28f, 80f, 36f)
                lineTo(80f, 58f)
                lineTo(60f, 80f)
                lineTo(36f, 80f)
                quadTo(28f, 80f, 28f, 72f)
                lineTo(28f, 36f)
                quadTo(28f, 28f, 36f, 28f)
                close()
            }
            drawPath(
                path = body,
                brush = Brush.linearGradient(
                    colors = listOf(Color.White, Color(0xFFD2F4E5)),
                    start = Offset(28f, 28f),
                    end = Offset(80f, 80f),
                ),
            )
            val fold = Path().apply {
                moveTo(80f, 58f)
                lineTo(68f, 58f)
                quadTo(60f, 58f, 60f, 66f)
                lineTo(60f, 80f)
                close()
            }
            drawPath(path = fold, color = Color(0xFF9ADFC4))
            drawLine(
                color = Color(0xFF0B7A55),
                start = Offset(38f, 42f),
                end = Offset(70f, 42f),
                strokeWidth = 5f,
                cap = StrokeCap.Round,
            )
            drawLine(
                color = Color(0xFF0B7A55),
                start = Offset(38f, 53f),
                end = Offset(58f, 53f),
                strokeWidth = 5f,
                cap = StrokeCap.Round,
            )
        }
    }
}
