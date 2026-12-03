package com.reignquiz.app.ui.theme

import androidx.compose.ui.graphics.Color

val DeepSpaceNavy = Color(0xFF050916)
val CosmicDarkBlue = Color(0xFF0A1330)
val NebulaPurple = Color(0xFF8B7CFF)
val NebulaBlue = Color(0xFF38B6E8)
val NebulaPink = Color(0xFFEE7FA3)
val SoftLavender = Color(0xFFC9C3FF)
val SoftWhite = Color(0xFFEEF1FF)
val ThrusterAmber = Color(0xFFFFB066)

data class ReignExtraColors(
    val isDark: Boolean,
    val bgTop: Color,
    val bgBase: Color,
    val bgBottom: Color,
    val glass: Color,
    val glassBorder: Color,
    val muted: Color,
    val barColor: Color,
    val nebulaPurple: Color,
    val nebulaBlue: Color,
    val nebulaPink: Color,
    val lavender: Color,
    val amber: Color
)

val DarkExtra = ReignExtraColors(
    isDark = true,
    bgTop = Color(0xFF070C20),
    bgBase = DeepSpaceNavy,
    bgBottom = Color(0xFF0A1028),
    glass = Color(0x14FFFFFF),
    glassBorder = Color(0x24FFFFFF),
    muted = Color(0xFF9AA3C7),
    barColor = Color(0xF2050916),
    nebulaPurple = NebulaPurple,
    nebulaBlue = NebulaBlue,
    nebulaPink = NebulaPink,
    lavender = SoftLavender,
    amber = ThrusterAmber
)

val LightExtra = ReignExtraColors(
    isDark = false,
    bgTop = Color(0xFFF7F6FF),
    bgBase = Color(0xFFEEF0FB),
    bgBottom = Color(0xFFE5EBFA),
    glass = Color(0xB3FFFFFF),
    glassBorder = Color(0x262B2F6B),
    muted = Color(0xFF5E6591),
    barColor = Color(0xF2F4F5FD),
    nebulaPurple = Color(0xFF5B4BDB),
    nebulaBlue = Color(0xFF1F8FC0),
    nebulaPink = Color(0xFFD6567F),
    lavender = Color(0xFF6C5CE7),
    amber = Color(0xFFE08A2E)
)
