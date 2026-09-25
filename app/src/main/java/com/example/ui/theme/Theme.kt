package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// =============================================================================
// INDUSTRIAL PRECISION THEME SYSTEM
// Light-First, CAD-inspired precision design with complete dark mode workstation support.
// =============================================================================

private val LightColorScheme = lightColorScheme(
    primary = IndustrialOrange,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFF0E5),
    onPrimaryContainer = Color(0xFF7A3600),
    secondary = EngineeringBlue,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE8F2FC),
    onSecondaryContainer = Color(0xFF0B3B63),
    tertiary = EngineeringGreen,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFE7F7ED),
    onTertiaryContainer = Color(0xFF144D2F),
    background = LightBgPrimary,
    onBackground = LightTextPrimary,
    surface = LightBgSecondary,
    onSurface = LightTextPrimary,
    surfaceVariant = Color(0xFFF0F3F7),
    onSurfaceVariant = LightTextSecondary,
    outline = LightBorder,
    outlineVariant = LightBorderSubtle,
    error = EngineeringRed,
    onError = Color.White,
    errorContainer = Color(0xFFFDE8E8),
    onErrorContainer = Color(0xFF6B1D1D)
)

private val DarkColorScheme = darkColorScheme(
    primary = IndustrialOrange,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF4A2508),
    onPrimaryContainer = Color(0xFFFFDBC7),
    secondary = EngineeringBlueDark,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF133654),
    onSecondaryContainer = Color(0xFFC7E2F8),
    tertiary = EngineeringGreenDark,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFF163E28),
    onTertiaryContainer = Color(0xFFBCE5CC),
    background = DarkBgPrimary,
    onBackground = DarkTextPrimary,
    surface = DarkBgSecondary,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkCard,
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkBorder,
    outlineVariant = DarkBorderSubtle,
    error = EngineeringRedDark,
    onError = Color.White,
    errorContainer = Color(0xFF4D1717),
    onErrorContainer = Color(0xFFF9C0C0)
)

@Composable
fun MechMateTheme(
    themePreference: String = "LIGHT", // "LIGHT", "DARK", or "SYSTEM"
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val systemInDark = isSystemInDarkTheme()
    val isDark = when (themePreference) {
        "DARK" -> true
        "LIGHT" -> false
        else -> systemInDark
    }

    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (isDark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        isDark -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
