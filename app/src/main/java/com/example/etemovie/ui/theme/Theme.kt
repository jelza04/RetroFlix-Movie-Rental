package com.example.etemovie.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val RetroFlixColorScheme = darkColorScheme(
    primary = RetroYellow,
    onPrimary = PureBlack,
    primaryContainer = RetroYellowDim,
    onPrimaryContainer = PureBlack,
    secondary = RetroYellowGlow,
    onSecondary = PureBlack,
    secondaryContainer = Color(0xFF262000),
    onSecondaryContainer = RetroYellow,
    tertiary = Color(0xFFFFFFFF),
    onTertiary = PureBlack,
    background = PureBlack,
    onBackground = TextPrimary,
    surface = DarkSurface,
    onSurface = TextPrimary,
    surfaceVariant = DarkCard,
    onSurfaceVariant = TextSecondary,
    error = CyberRed,
    onError = PureBlack,
    outline = RetroYellowDim,
    outlineVariant = Color(0xFF2A261A),
    scrim = Color(0x80000000)
)

@Composable
fun RetroFlixTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = RetroFlixColorScheme,
        typography = RetroFlixTypography,
        content = content
    )
}