package com.reignquiz.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import com.reignquiz.app.ui.theme.ReignTheme

@Composable
fun Starship(modifier: Modifier = Modifier) {
    val c = ReignTheme.colors
    Canvas(modifier.aspectRatio(3f)) {
        val w = size.width
        val h = size.height

        val points = listOf(
            1.00f to 0.50f,
            0.55f to 0.30f,
            0.28f to 0.04f,
            0.22f to 0.30f,
            0.02f to 0.38f,
            0.02f to 0.62f,
            0.22f to 0.70f,
            0.28f to 0.96f,
            0.55f to 0.70f
        )
        val hull = Path().apply {
            points.forEachIndexed { index, (x, y) ->
                if (index == 0) moveTo(x * w, y * h) else lineTo(x * w, y * h)
            }
            close()
        }

        // Cahaya mesin (satu-satunya aksen hangat)
        val thruster = Offset(w * 0.02f, h * 0.5f)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(c.amber.copy(alpha = 0.80f), Color.Transparent),
                center = thruster,
                radius = h * 0.75f
            ),
            radius = h * 0.75f,
            center = thruster
        )

        // Badan kapal
        drawPath(
            path = hull,
            brush = Brush.horizontalGradient(
                listOf(c.muted.copy(alpha = 0.35f), c.lavender.copy(alpha = 0.90f))
            )
        )
        drawPath(
            path = hull,
            color = c.lavender.copy(alpha = 0.65f),
            style = Stroke(width = 1.dp.toPx())
        )

        // Garis kokpit
        drawLine(
            color = c.nebulaBlue,
            start = Offset(w * 0.62f, h * 0.5f),
            end = Offset(w * 0.88f, h * 0.5f),
            strokeWidth = 1.5.dp.toPx(),
            cap = StrokeCap.Round
        )
    }
}
