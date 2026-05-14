package com.jenugumpu.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = HoneyAmber,
    onPrimary = Color(0xFF1C1007),
    primaryContainer = HoneyDark,
    onPrimaryContainer = HoneyLight,
    secondary = ForestGreen,
    onSecondary = CreamWhite,
    background = Color(0xFF1C1007),
    onBackground = Color(0xFFFEF3C7),
    surface = Color(0xFF2A1A05),
    onSurface = Color(0xFFFEF3C7),
    error = Color(0xFFEF4444)
)

private val LightColorScheme = lightColorScheme(
    primary = HoneyGold,
    onPrimary = CreamWhite,
    primaryContainer = HoneyLight,
    onPrimaryContainer = HoneyDark,
    secondary = ForestGreen,
    onSecondary = CreamWhite,
    secondaryContainer = ForestLight,
    onSecondaryContainer = ForestGreen,
    tertiary = WarmOrange,
    background = CreamWhite,
    onBackground = EarthBrown,
    surface = Color(0xFFFFFEF5),
    onSurface = EarthBrown,
    surfaceVariant = HoneyLight,
    onSurfaceVariant = HoneyDark,
    outline = SoftYellow,
    error = Color(0xFFDC2626)
)

@Composable
fun JenuGumpuTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
