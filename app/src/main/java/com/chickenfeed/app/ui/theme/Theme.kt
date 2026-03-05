package com.chickenfeed.app.ui.theme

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

private val PrimaryColor = Color(0xFFFF6B35)
private val PrimaryVariant = Color(0xFFE55A2B)
private val SecondaryColor = Color(0xFFFFB347)
private val SecondaryVariant = Color(0xFFE59A30)
private val BackgroundColor = Color(0xFFFFFAF5)
private val SurfaceColor = Color(0xFFFFFFFF)
private val OnPrimaryColor = Color(0xFFFFFFFF)
private val OnSecondaryColor = Color(0xFFFFFFFF)
private val OnBackgroundColor = Color(0xFF1A1A1A)
private val OnSurfaceColor = Color(0xFF1A1A1A)
private val ErrorColor = Color(0xFFFF5252)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryColor,
    onPrimary = OnPrimaryColor,
    primaryContainer = Color(0xFFFFE0D6),
    onPrimaryContainer = Color(0xFF3D0F00),
    secondary = SecondaryColor,
    onSecondary = OnSecondaryColor,
    secondaryContainer = Color(0xFFFFE8CC),
    onSecondaryContainer = Color(0xFF3D2A00),
    tertiary = PrimaryVariant,
    background = BackgroundColor,
    onBackground = OnBackgroundColor,
    surface = SurfaceColor,
    onSurface = OnSurfaceColor,
    error = ErrorColor,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryColor,
    onPrimary = OnPrimaryColor,
    primaryContainer = PrimaryVariant,
    onPrimaryContainer = Color(0xFFFFD6CC),
    secondary = SecondaryColor,
    onSecondary = OnSecondaryColor,
    secondaryContainer = SecondaryVariant,
    onSecondaryContainer = Color(0xFFFFE8CC),
    tertiary = SecondaryVariant,
    background = Color(0xFF1A1A1A),
    onBackground = Color(0xFFF5F5F5),
    surface = Color(0xFF2D2D2D),
    onSurface = Color(0xFFF5F5F5),
    error = ErrorColor,
    onError = Color.White
)

@Composable
fun ChickenFeedTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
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
            window.statusBarColor = colorScheme.primaryContainer.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
