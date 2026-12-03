package com.reignquiz.app.ui.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddCircle
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.reignquiz.app.ui.components.NebulaBackground
import com.reignquiz.app.ui.screens.common.PlaceholderScreen
import com.reignquiz.app.ui.screens.dashboard.DashboardScreen
import com.reignquiz.app.ui.screens.settings.SettingsScreen
import com.reignquiz.app.ui.screens.splash.SplashScreen
import com.reignquiz.app.ui.theme.ReignTheme
import com.reignquiz.app.ui.theme.ThemeMode

object Routes {
    const val SPLASH = "splash"
    const val HOME = "home"
    const val QUIZZES = "quizzes"
    const val CREATE = "create"
    const val HISTORY = "history"
    const val SETTINGS = "settings"
}

private data class BottomTab(val route: String, val label: String, val icon: ImageVector)

private val bottomTabs = listOf(
    BottomTab(Routes.HOME, "Home", Icons.Rounded.Home),
    BottomTab(Routes.QUIZZES, "Quizzes", Icons.Rounded.Folder),
    BottomTab(Routes.CREATE, "Create", Icons.Rounded.AddCircle),
    BottomTab(Routes.HISTORY, "History", Icons.Rounded.History),
    BottomTab(Routes.SETTINGS, "Settings", Icons.Rounded.Settings)
)

@Composable
fun ReignQuizAppRoot(
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBar = currentRoute != null && currentRoute != Routes.SPLASH

    fun goTo(route: String) {
        navController.navigate(route) {
            popUpTo(Routes.HOME) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    NebulaBackground {
        Scaffold(
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onBackground,
            bottomBar = {
                if (showBar) {
                    ReignBottomBar(currentRoute = currentRoute, onSelect = { goTo(it) })
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Routes.SPLASH,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(Routes.SPLASH) {
                    SplashScreen(
                        onFinished = {
                            navController.navigate(Routes.HOME) {
                                popUpTo(Routes.SPLASH) { inclusive = true }
                            }
                        }
                    )
                }
                composable(Routes.HOME) {
                    DashboardScreen(onNavigate = { goTo(it) })
                }
                composable(Routes.QUIZZES) {
                    PlaceholderScreen(
                        title = "My Quizzes",
                        message = "Daftar kuis yang tersimpan akan tampil di sini.",
                        icon = Icons.Rounded.Folder
                    )
                }
                composable(Routes.CREATE) {
                    PlaceholderScreen(
                        title = "Create",
                        message = "Pembuat kuis manual dan AI Quiz Generator akan hadir di sini.",
                        icon = Icons.Rounded.AddCircle
                    )
                }
                composable(Routes.HISTORY) {
                    PlaceholderScreen(
                        title = "History",
                        message = "Riwayat pengerjaan dan statistikmu akan tampil di sini.",
                        icon = Icons.Rounded.History
                    )
                }
                composable(Routes.SETTINGS) {
                    SettingsScreen(
                        themeMode = themeMode,
                        onThemeModeChange = onThemeModeChange
                    )
                }
            }
        }
    }
}

@Composable
private fun ReignBottomBar(currentRoute: String?, onSelect: (String) -> Unit) {
    val c = ReignTheme.colors
    Column {
        HorizontalDivider(color = c.glassBorder, thickness = 1.dp)
        NavigationBar(
            containerColor = c.barColor,
            tonalElevation = 0.dp
        ) {
            bottomTabs.forEach { tab ->
                NavigationBarItem(
                    selected = currentRoute == tab.route,
                    onClick = { onSelect(tab.route) },
                    icon = { Icon(tab.icon, contentDescription = tab.label) },
                    label = { Text(tab.label, fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.18f),
                        unselectedIconColor = c.muted,
                        unselectedTextColor = c.muted
                    )
                )
            }
        }
    }
}
