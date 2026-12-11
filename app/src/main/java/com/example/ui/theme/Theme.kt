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

enum class ThemeMode {
    LIGHT,
    DARK,
    SYSTEM
}

private val DarkColorScheme =
    darkColorScheme(
        primary = AgriLightGreen,
        onPrimary = Color.Black,
        primaryContainer = AgriDarkGreen,
        onPrimaryContainer = Color(0xFFC8E6C9),
        secondary = Color(0xFF81C784),
        onSecondary = Color.Black,
        surface = AgriSurfaceDark,
        onSurface = Color(0xFFE8F5E9),
        onSurfaceVariant = AgriLightGreen, // Replaced gray with green as requested
        error = WarningRed,
        errorContainer = WarningRedContainer,
        onErrorContainer = Color(0xFFB71C1C)
    )

private val LightColorScheme =
    lightColorScheme(
        primary = AgriGreen,
        onPrimary = Color.White,
        primaryContainer = AgriContainerGreen,
        onPrimaryContainer = AgriDarkGreen,
        secondary = AgriLightGreen,
        onSecondary = Color.White,
        surface = AgriSurfaceLight,
        onSurface = Color(0xFF1A3320),
        onSurfaceVariant = AgriTextGreen, // Replaced gray with green as requested
        error = WarningRed,
        errorContainer = WarningRedContainer,
        onErrorContainer = Color(0xFFB71C1C)
    )

@Composable
fun MyApplicationTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    darkTheme: Boolean = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    },
    dynamicColor: Boolean = false, // Set to false to enforce our rich agricultural green theme
    content: @Composable () -> Unit,
) {
    val colorScheme =
        when {
            dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
                val context = LocalContext.current
                if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
            }
            darkTheme -> DarkColorScheme
            else -> LightColorScheme
        }

    MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
