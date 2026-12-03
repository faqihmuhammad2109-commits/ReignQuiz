package com.reignquiz.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.reignquiz.app.ui.theme.ReignTheme

private fun DrawScope.drawSparkle(center: Offset, radius: Float, color: Color) {
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        quadraticTo(center.x, center.y, center.x + radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y + radius)
        quadraticTo(center.x, center.y, center.x - radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y - radius)
        close()
    }
    drawPath(path, color)
}

@Composable
fun ReignLogo(logoSize: Dp, modifier: Modifier = Modifier) {
    val c = ReignTheme.colors
    Box(modifier.size(logoSize), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val radius = this.size.minDimension / 2f

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(c.nebulaPurple.copy(alpha = 0.40f), Color.Transparent),
                    radius = radius
                ),
                radius = radius
            )
            drawCircle(
                brush = Brush.sweepGradient(
                    listOf(c.nebulaBlue, c.nebulaPurple, c.nebulaPink, c.nebulaBlue)
                ),
                radius = radius * 0.74f,
                style = Stroke(width = radius * 0.07f)
            )
            drawSparkle(
                center = Offset(this.size.width * 0.80f, this.size.height * 0.22f),
                radius = radius * 0.17f,
                color = if (c.isDark) Color.White else c.nebulaPurple
            )
        }
        Text(
            text = "R",
            fontSize = (logoSize.value * 0.44f).sp,
            fontWeight = FontWeight.Black,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
