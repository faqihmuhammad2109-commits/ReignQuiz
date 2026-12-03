package com.reignquiz.app.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.reignquiz.app.ui.theme.ReignTheme
import kotlin.random.Random

private data class Star(
    val x: Float,
    val y: Float,
    val radius: Float,
    val alpha: Float,
    val group: Int
)

private fun generateStars(count: Int): List<Star> {
    val rnd = Random(7)
    return List(count) {
        Star(
            x = rnd.nextFloat(),
            y = rnd.nextFloat(),
            radius = 0.4f + rnd.nextFloat() * 1.1f,
            alpha = 0.35f + rnd.nextFloat() * 0.6f,
            group = rnd.nextInt(3)
        )
    }
}

private fun DrawScope.glow(center: Offset, radius: Float, color: Color, alpha: Float) {
    drawRect(
        Brush.radialGradient(
            colors = listOf(color.copy(alpha = alpha), Color.Transparent),
            center = center,
            radius = radius
        )
    )
}

@Composable
fun NebulaBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val c = ReignTheme.colors
    val stars = remember { generateStars(110) }
    val transition = rememberInfiniteTransition(label = "twinkle")
    val twinkle by transition.animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "twinkleValue"
    )

    Box(modifier.fillMaxSize().background(c.bgBase)) {
        // Layer statis: nebula, cakrawala planet (tidak digambar ulang tiap frame)
        Canvas(Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            drawRect(Brush.verticalGradient(listOf(c.bgTop, c.bgBase, c.bgBottom)))

            glow(Offset(w * 0.80f, h * 0.10f), w * 0.95f, c.nebulaBlue, if (c.isDark) 0.40f else 0.20f)
            glow(Offset(w * 0.15f, h * 0.38f), w * 0.80f, c.nebulaPurple, if (c.isDark) 0.20f else 0.12f)
            glow(Offset(w * 0.55f, h * 0.68f), w * 0.85f, c.nebulaPink, if (c.isDark) 0.26f else 0.16f)

            // Cakrawala orbit planet
            val arcRadius = w * 1.5f
            val arcCenter = Offset(w / 2f, h * 0.84f + arcRadius)
            if (c.isDark) {
                drawCircle(
                    color = c.bgBase.copy(alpha = 0.60f),
                    radius = arcRadius,
                    center = arcCenter
                )
            }
            drawCircle(
                brush = Brush.horizontalGradient(
                    listOf(Color.Transparent, c.lavender.copy(alpha = 0.12f), Color.Transparent)
                ),
                radius = arcRadius,
                center = arcCenter,
                style = Stroke(width = 18.dp.toPx())
            )
            drawCircle(
                brush = Brush.horizontalGradient(
                    listOf(Color.Transparent, c.lavender.copy(alpha = 0.55f), Color.Transparent)
                ),
                radius = arcRadius,
                center = arcCenter,
                style = Stroke(width = 1.5.dp.toPx())
            )
        }

        // Layer bintang berkelip (hanya mode gelap)
        if (c.isDark) {
            Canvas(Modifier.fillMaxSize()) {
                val tw = twinkle
                stars.forEach { s ->
                    val factor = when (s.group) {
                        0 -> 1f
                        1 -> tw
                        else -> (1.35f - tw).coerceIn(0.35f, 1f)
                    }
                    drawCircle(
                        color = Color.White.copy(alpha = (s.alpha * factor).coerceIn(0f, 1f)),
                        radius = s.radius.dp.toPx(),
                        center = Offset(s.x * size.width, s.y * size.height)
                    )
                }
            }
        }

        content()
    }
}
