package com.example.kathey.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = SkyBlue,
    secondary = GrassGreen,
    tertiary = BrightOrange,
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    primaryContainer = Color(0xFF004D66),
    secondaryContainer = Color(0xFF1B3300)
)

private val LightColorScheme = lightColorScheme(
    primary = SkyBlue,
    secondary = GrassGreen,
    tertiary = BrightOrange,
    background = Color(0xFFFFFFFF),
    surface = Color(0xFFF5F5F5),
    primaryContainer = SoftSkyBlue,
    secondaryContainer = SoftGreen,
    tertiaryContainer = SoftOrange,
    surfaceVariant = SoftYellow
)

@Composable
fun KatheyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        val window = (view.context as Activity).window
        window.statusBarColor = colorScheme.primary.toArgb()
        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
