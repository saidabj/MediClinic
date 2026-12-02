package com.example.projetdevmobile.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val MediLightColorScheme = lightColorScheme(
    primary = MediBlue,
    onPrimary = MediSurface,
    primaryContainer = MediBlueLight,
    onPrimaryContainer = MediBlueDark,
    secondary = MediFooterBg,
    onSecondary = MediSurface,
    background = MediBackground,
    onBackground = MediTextPrimary,
    surface = MediSurface,
    onSurface = MediTextPrimary,
    surfaceVariant = MediBlueLight,
    onSurfaceVariant = MediTextSecondary,
    outline = MediBorder
)

@Composable
fun ProjetdevmobileTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MediLightColorScheme,
        typography = Typography,
        content = content
    )
}
