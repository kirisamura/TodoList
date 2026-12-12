package com.example.gamebacklog.presentation.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Пользовательская палитра. Цветовые роли можно импортировать из Material Theme Builder.
val LightColors = lightColorScheme(
    primary = Color(0xFF5256A9), onPrimary = Color.White,
    primaryContainer = Color(0xFFE2DFFF), onPrimaryContainer = Color(0xFF0D0E4E),
    secondary = Color(0xFF5C5D72), onSecondary = Color.White,
    secondaryContainer = Color(0xFFE1E0F9), onSecondaryContainer = Color(0xFF191A2C),
    tertiary = Color(0xFF006B5F), onTertiary = Color.White,
    tertiaryContainer = Color(0xFF9EF2DF), onTertiaryContainer = Color(0xFF00201B),
    background = Color(0xFFFBF8FF), onBackground = Color(0xFF1B1B21),
    surface = Color(0xFFFBF8FF), onSurface = Color(0xFF1B1B21),
    surfaceVariant = Color(0xFFE4E1EC), onSurfaceVariant = Color(0xFF47464F),
    surfaceContainerHighest = Color(0xFFE6E1EB),
    outline = Color(0xFF787680), error = Color(0xFFBA1A1A), onError = Color.White
)
val DarkColors = darkColorScheme(
    primary = Color(0xFFC2C1FF), onPrimary = Color(0xFF222575),
    primaryContainer = Color(0xFF3A3D90), onPrimaryContainer = Color(0xFFE2DFFF),
    secondary = Color(0xFFC5C4DD), onSecondary = Color(0xFF2E2F42),
    secondaryContainer = Color(0xFF454559), onSecondaryContainer = Color(0xFFE1E0F9),
    tertiary = Color(0xFF82D6C4), onTertiary = Color(0xFF00382F),
    tertiaryContainer = Color(0xFF005046), onTertiaryContainer = Color(0xFF9EF2DF),
    background = Color(0xFF131318), onBackground = Color(0xFFE5E1E9),
    surface = Color(0xFF131318), onSurface = Color(0xFFE5E1E9),
    surfaceVariant = Color(0xFF47464F), onSurfaceVariant = Color(0xFFC9C5D0),
    surfaceContainerHighest = Color(0xFF35343B),
    outline = Color(0xFF928F9A), error = Color(0xFFFFB4AB), onError = Color(0xFF690005)
)
