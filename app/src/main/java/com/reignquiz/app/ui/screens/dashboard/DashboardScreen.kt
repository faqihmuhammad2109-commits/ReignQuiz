package com.reignquiz.app.ui.screens.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddCircle
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.reignquiz.app.ui.components.GlassCard
import com.reignquiz.app.ui.components.GradientButton
import com.reignquiz.app.ui.components.ReignLogo
import com.reignquiz.app.ui.components.SectionTitle
import com.reignquiz.app.ui.components.StatTile
import com.reignquiz.app.ui.components.Starship
import com.reignquiz.app.ui.navigation.Routes
import com.reignquiz.app.ui.theme.ReignTheme
import java.time.LocalTime

private fun greetingNow(): String {
    return when (LocalTime.now().hour) {
        in 4..10 -> "Selamat pagi"
        in 11..14 -> "Selamat siang"
        in 15..17 -> "Selamat sore"
        else -> "Selamat malam"
    }
}

@Composable
fun DashboardScreen(onNavigate: (String) -> Unit) {
    val c = ReignTheme.colors
    val greeting = remember { greetingNow() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
            .padding(top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Header
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = greeting,
                    style = MaterialTheme.typography.labelLarge,
                    color = c.muted
                )
                Text(
                    text = "Stargazer",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            ReignLogo(logoSize = 52.dp)
        }

        // Hero
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "MISSION CONTROL",
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.labelSmall,
                    letterSpacing = 2.sp,
                    color = c.lavender
                )
                Starship(Modifier.width(72.dp))
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = "Ubah dokumen jadi kuis",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Buat soal dengan AI, lalu kuasai lewat latihan.",
                style = MaterialTheme.typography.bodyMedium,
                color = c.muted
            )
            Spacer(Modifier.height(16.dp))
            GradientButton(
                text = "AI Quiz Generator",
                icon = Icons.Rounded.AutoAwesome,
                onClick = { onNavigate(Routes.CREATE) },
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Statistik (data asli terhubung di fase database)
        SectionTitle("Statistik belajar")
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatTile("Total Kuis", "0", Modifier.weight(1f))
            StatTile("Total Soal", "0", Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatTile("Pengerjaan", "0", Modifier.weight(1f))
            StatTile("Rata-rata Skor", "–", Modifier.weight(1f))
        }

        // Progress
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Progress belajar",
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "0%",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = { 0f },
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                trackColor = c.glassBorder
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = "Selesaikan kuis pertamamu untuk melihat progres.",
                style = MaterialTheme.typography.bodyMedium,
                color = c.muted
            )
        }

        // Aksi cepat
        SectionTitle("Aksi cepat")
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            QuickAction(
                icon = Icons.Rounded.AddCircle,
                label = "Create Quiz",
                onClick = { onNavigate(Routes.CREATE) },
                modifier = Modifier.weight(1f)
            )
            QuickAction(
                icon = Icons.Rounded.AutoAwesome,
                label = "AI Generator",
                onClick = { onNavigate(Routes.CREATE) },
                modifier = Modifier.weight(1f)
            )
            QuickAction(
                icon = Icons.Rounded.Description,
                label = "Import Doc",
                onClick = { onNavigate(Routes.CREATE) },
                modifier = Modifier.weight(1f)
            )
        }

        // Recent
        SectionTitle("Recent quizzes")
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Belum ada kuis",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Kuis yang kamu buat akan tersimpan offline di perangkatmu.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = c.muted,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(16.dp))
                GradientButton(
                    text = "Create Quiz",
                    onClick = { onNavigate(Routes.CREATE) }
                )
            }
        }
    }
}

@Composable
private fun QuickAction(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    GlassCard(modifier = modifier, onClick = onClick, contentPadding = 14.dp) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(26.dp)
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )
        }
    }
}
