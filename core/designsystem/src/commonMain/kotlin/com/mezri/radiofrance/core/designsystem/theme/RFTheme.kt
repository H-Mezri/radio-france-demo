package com.mezri.radiofrance.core.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import com.mezri.radiofrance.core.designsystem.theme.RFTheme.colors

internal val LocalRFColors = staticCompositionLocalOf { DarkRFColors }

@Composable
fun RFTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalRFColors provides DarkRFColors) {
        MaterialTheme(
            colorScheme = darkColorScheme(
                primary = colors.accent,
                background = colors.background,
                surface = colors.surface,
                onBackground = colors.textPrimary,
                onSurface = colors.textPrimary,
                error = colors.live,
            ),
            content = content,
        )
    }
}

object RFTheme {
    val colors: RFColors
        @Composable get() = LocalRFColors.current
}