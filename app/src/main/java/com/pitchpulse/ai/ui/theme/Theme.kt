package com.pitchpulse.ai.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val PitchPulseColorScheme = lightColorScheme(
    primary = PulseBlue,
    onPrimary = Color.White,
    primaryContainer = PulseBlueSoft,
    onPrimaryContainer = PulseBlueDark,
    secondary = PulsePurple,
    onSecondary = Color.White,
    secondaryContainer = PulsePurpleSoft,
    onSecondaryContainer = PulsePurpleDark,
    background = SurfaceCanvas,
    onBackground = TextPrimary,
    surface = SurfaceCard,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceVariantSoft,
    onSurfaceVariant = TextSecondary,
    outline = TextSecondary,
    outlineVariant = OutlineSubtle,
    error = WarningAccent,
    onError = Color.White,
    errorContainer = WarningContainer,
    onErrorContainer = WarningText,
)

@Composable
fun PitchPulseTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = PitchPulseColorScheme,
        typography = PitchPulseTypography,
        content = content,
    )
}
