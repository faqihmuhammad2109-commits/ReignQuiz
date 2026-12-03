package com.reignquiz.app.ui.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.reignquiz.app.ui.components.GlassCard
import com.reignquiz.app.ui.components.SectionTitle
import com.reignquiz.app.ui.theme.ReignTheme
import com.reignquiz.app.ui.theme.ThemeMode

@Composable
fun SettingsScreen(
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit
) {
    val c = ReignTheme.colors
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
            .padding(top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        SectionTitle("Tampilan")
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Text("Theme Mode", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ThemeOption("Dark", themeMode == ThemeMode.DARK, { onThemeModeChange(ThemeMode.DARK) }, Modifier.weight(1f))
                ThemeOption("Light", themeMode == ThemeMode.LIGHT, { onThemeModeChange(ThemeMode.LIGHT) }, Modifier.weight(1f))
                ThemeOption("System", themeMode == ThemeMode.SYSTEM, { onThemeModeChange(ThemeMode.SYSTEM) }, Modifier.weight(1f))
            }
        }

        SectionTitle("AI")
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Text("Gemini API", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Pengaturan kunci API akan tersedia di pembaruan berikutnya. Kunci disimpan lokal di perangkatmu dan tidak pernah ditampilkan.",
                style = MaterialTheme.typography.bodyMedium,
                color = c.muted
            )
        }

        SectionTitle("Tentang")
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Text("REIGNQUIZ", style = MaterialTheme.typography.titleMedium, letterSpacing = 3.sp)
            Spacer(Modifier.height(4.dp))
            Text(
                text = "LEARN • PRACTICE • MASTER",
                style = MaterialTheme.typography.labelMedium,
                color = c.lavender,
                letterSpacing = 2.sp
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = "Versi 0.2.0",
                style = MaterialTheme.typography.bodyMedium,
                color = c.muted
            )
        }
    }
}

@Composable
private fun ThemeOption(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val c = ReignTheme.colors
    val shape = RoundedCornerShape(16.dp)
    val primary = MaterialTheme.colorScheme.primary
    Box(
        modifier = modifier
            .clip(shape)
            .background(if (selected) primary.copy(alpha = 0.16f) else Color.Transparent)
            .border(1.dp, if (selected) primary else c.glassBorder, shape)
            .clickable(onClick = onClick)
            .padding(vertical = 14.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = if (selected) primary else MaterialTheme.colorScheme.onSurface,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}
