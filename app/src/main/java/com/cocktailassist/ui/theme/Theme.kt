package com.cocktailassist.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = Amber80,
    onPrimary = Color(0xFF3D2800),
    primaryContainer = Color(0xFF5A3C00),
    onPrimaryContainer = Amber80,
    secondary = Teal80,
    onSecondary = Color(0xFF003733),
    secondaryContainer = Color(0xFF00504A),
    onSecondaryContainer = Teal80,
    tertiary = Coral80,
    onTertiary = Color(0xFF4A0600),
    background = SurfaceDark,
    onBackground = OnSurfaceDark,
    surface = SurfaceVariantDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = CardDark,
    onSurfaceVariant = Color(0xFFCCCCCC),
    outline = Color(0xFF9E9E9E)
)

private val LightColorScheme = lightColorScheme(
    primary = Amber40,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFE0B2),
    onPrimaryContainer = Color(0xFF3D2800),
    secondary = Teal40,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFB2DFDB),
    onSecondaryContainer = Color(0xFF003733),
    tertiary = Coral40,
    onTertiary = Color.White,
    background = Color(0xFFFFFBF0),
    onBackground = Color(0xFF1A1A1A),
    surface = Color(0xFFFFF8E1),
    onSurface = Color(0xFF1A1A1A),
    surfaceVariant = Color(0xFFFFECB3),
    onSurfaceVariant = Color(0xFF3D3D3D),
    outline = Color(0xFF9E9E9E)
)

@Composable
fun CocktailAssistTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
