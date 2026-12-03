package com.reignquiz.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.reignquiz.app.ui.navigation.ReignQuizAppRoot
import com.reignquiz.app.ui.screens.settings.ThemeViewModel
import com.reignquiz.app.ui.theme.ReignQuizTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val themeViewModel: ThemeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val mode by themeViewModel.mode.collectAsStateWithLifecycle()
            ReignQuizTheme(mode = mode) {
                ReignQuizAppRoot(
                    themeMode = mode,
                    onThemeModeChange = themeViewModel::setMode
                )
            }
        }
    }
}
