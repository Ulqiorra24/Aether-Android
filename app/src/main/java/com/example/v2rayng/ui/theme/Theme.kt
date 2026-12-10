package com.example.v2rayng.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFDCA6CE),
    onPrimary = Color(0xFF2B1929),
    primaryContainer = Color(0xFF492D49),
    onPrimaryContainer = Color(0xFFF4D6ED),
    secondary = Color(0xFFC9A6FF),
    onSecondary = Color(0xFF291F3A),
    secondaryContainer = Color(0xFF3B3050),
    onSecondaryContainer = Color(0xFFE9DDF7),
    tertiary = Color(0xFF6CF1B6),
    background = Color(0xFF170E24),
    onBackground = Color(0xFFF5EFF7),
    surface = Color(0xFF1E132D),
    onSurface = Color(0xFFF5EFF7),
    surfaceVariant = Color(0xFF2A193A),
    onSurfaceVariant = Color(0xFFC4B4C8),
    surfaceContainer = Color(0xFF241632),
    outline = Color(0xFF9D7794),
    outlineVariant = Color(0xFF634179)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF7041A4),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFEEDCFF),
    onPrimaryContainer = Color(0xFF301451),
    secondary = Color(0xFF685777),
    tertiary = Color(0xFF087550),
    background = Color(0xFFFAF7FF),
    onBackground = Color(0xFF21172E),
    surface = Color(0xFFFFFBFF),
    onSurface = Color(0xFF21172E),
    surfaceVariant = Color(0xFFF0E8F7),
    onSurfaceVariant = Color(0xFF6C6078),
    outline = Color(0xFF897895),
    outlineVariant = Color(0xFFDED2E8)
)

private val ClassicDarkColorScheme = darkColorScheme(
    primary = Color(0xFFD0B5FF),
    onPrimary = Color(0xFF301451),
    primaryContainer = Color(0xFF4C2876),
    onPrimaryContainer = Color(0xFFEEDFFF),
    secondary = Color(0xFFCBBBDC),
    tertiary = Color(0xFFF2B4D6),
    background = Color(0xFF100C19),
    onBackground = Color(0xFFF6F0FF),
    surface = Color(0xFF1B1526),
    onSurface = Color(0xFFF6F0FF),
    surfaceVariant = Color(0xFF2B2239),
    onSurfaceVariant = Color(0xFFC1B6CF),
    outline = Color(0xFF81718F),
    outlineVariant = Color(0xFF40334F)
)

private val ClassicLightColorScheme = lightColorScheme(
    primary = Color(0xFF7041A4),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFEEDCFF),
    onPrimaryContainer = Color(0xFF301451),
    secondary = Color(0xFF685777),
    tertiary = Color(0xFF984875),
    background = Color(0xFFFAF7FF),
    onBackground = Color(0xFF21172E),
    surface = Color(0xFFFFFBFF),
    onSurface = Color(0xFF21172E),
    surfaceVariant = Color(0xFFF0E8F7),
    onSurfaceVariant = Color(0xFF6C6078),
    outline = Color(0xFF897895),
    outlineVariant = Color(0xFFDED2E8)
)

internal val LocalClassicTheme = staticCompositionLocalOf { false }

private val AetherShapes = Shapes(
    extraSmall = RoundedCornerShape(5.dp),
    small = RoundedCornerShape(7.dp),
    medium = RoundedCornerShape(9.dp),
    large = RoundedCornerShape(12.dp),
    extraLarge = RoundedCornerShape(16.dp)
)

@Composable
fun AetherTheme(
    themeMode: String = "Dark",
    classicTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val systemDark = isSystemInDarkTheme()
    val darkTheme = when (themeMode) {
        "Dark" -> true
        "Light" -> false
        else -> systemDark
    }
    val colors = when {
        classicTheme && darkTheme -> ClassicDarkColorScheme
        classicTheme -> ClassicLightColorScheme
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
    CompositionLocalProvider(LocalClassicTheme provides classicTheme) {
        MaterialTheme(
            colorScheme = colors,
            typography = Typography,
            shapes = if (classicTheme) Shapes() else AetherShapes,
            content = content
        )
    }
}
