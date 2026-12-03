package com.reignquiz.app.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

enum class ThemeMode { SYSTEM, DARK, LIGHT }

val LocalReignColors = staticCompositionLocalOf { DarkExtra }

object ReignTheme {
    val colors: ReignExtraColors
        @Composable get() = LocalReignColors.current
}

private val DarkScheme = darkColorScheme(
    primary = NebulaPurple,
    onPrimary = DeepSpaceNavy,
    secondary = NebulaBlue,
    onSecondary = DeepSpaceNavy,
    tertiary = NebulaPink,
    background = DeepSpaceNavy,
    onBackground = SoftWhite,
    surface = CosmicDarkBlue,
    onSurface = SoftWhite,
    surfaceVariant = Color(0xFF141C3D),
    onSurfaceVariant = Color(0xFF9AA3C7),
    outline = Color(0x33FFFFFF)
)

private val LightScheme = lightColorScheme(
    primary = Color(0xFF5B4BDB),
    onPrimary = Color.White,
    secondary = Color(0xFF1F8FC0),
    onSecondary = Color.White,
    tertiary = Color(0xFFD6567F),
    background = Color(0xFFEEF0FB),
    onBackground = Color(0xFF12163A),
    surface = Color(0xFFF7F6FF),
    onSurface = Color(0xFF12163A),
    surfaceVariant = Color(0xFFE3E6F7),
    onSurfaceVariant = Color(0xFF5E6591),
    outline = Color(0x332B2F6B)
)

@Composable
fun ReignQuizTheme(mode: ThemeMode, content: @Composable () -> Unit) {
    val dark = when (mode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !dark
            controller.isAppearanceLightNavigationBars = !dark
        }
    }

    CompositionLocalProvider(
        LocalReignColors provides (if (dark) DarkExtra else LightExtra)
    ) {
        MaterialTheme(
            colorScheme = if (dark) DarkScheme else LightScheme,
            typography = ReignTypography,
            content = content
        )
    }
}
