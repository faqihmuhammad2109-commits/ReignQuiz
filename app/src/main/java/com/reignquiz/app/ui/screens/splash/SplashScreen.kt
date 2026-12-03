package com.reignquiz.app.ui.screens.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.reignquiz.app.ui.components.ReignLogo
import com.reignquiz.app.ui.components.Starship
import com.reignquiz.app.ui.theme.ReignTheme
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val c = ReignTheme.colors
    val progress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        progress.animateTo(1f, tween(1100, easing = FastOutSlowInEasing))
        delay(600)
        onFinished()
    }

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.graphicsLayer {
                alpha = progress.value
                val s = 0.85f + 0.15f * progress.value
                scaleX = s
                scaleY = s
            }
        ) {
            ReignLogo(logoSize = 120.dp)
            Spacer(Modifier.height(24.dp))
            Text(
                text = "REIGNQUIZ",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 6.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "LEARN • PRACTICE • MASTER",
                style = MaterialTheme.typography.labelMedium,
                letterSpacing = 3.sp,
                color = c.lavender
            )
        }

        Starship(
            Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 96.dp)
                .width(120.dp)
                .graphicsLayer {
                    alpha = progress.value * 0.9f
                    translationX = (progress.value * 2f - 1f) * 60.dp.toPx()
                }
        )
    }
}
