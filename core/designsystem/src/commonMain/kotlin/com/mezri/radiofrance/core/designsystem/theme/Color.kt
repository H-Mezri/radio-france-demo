package com.mezri.radiofrance.core.designsystem.theme

import androidx.compose.ui.graphics.Color

data class RFColors(
    val background: Color,
    val playerBackground: Color,
    val playerScrim: Color,
    val surface: Color,
    val border: Color,
    val accent: Color,
    val live: Color,
    val textPrimary: Color,
    val textSecondary: Color,
)

internal val DarkRFColors = RFColors(
    background = Color(0xFF0E0E12),
    playerBackground = Color(0xFF1C1C24),
    playerScrim = Color(0xB30E0E12),
    surface = Color(0xFF1C1D24),
    border = Color(0x33FFFFFF),
    accent = Color(0xFFE2477A),
    live = Color(0xFFFF4D57),
    textPrimary = Color(0xFFFFFFFF),
    textSecondary = Color(0xFF9A9AA5),
)

object StationColors {
    val Fip = Color(0xFFE4007C)
    val FranceCulture = Color(0xFF6B2C8F)
    val FranceInter = Color(0xFFD7001D)
    val FranceMusique = Color(0xFFB3005E)
    val FranceInfo = Color(0xFFB87D00)
    val Mouv = Color(0xFF2F6BFF)
    val Default = Color(0xFF9A9AA5)
}
