package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

@Immutable
data class TurbineExtraColors(
    val isDark: Boolean,
    val bgDeep: Color,
    val bgSecondary: Color,
    val cardBg: Color,
    val cardElevated: Color,
    val border: Color,
    val borderGlow: Color,
    val textMuted: Color,
    val stageInlet: Color = StageInlet,
    val stageCompressor: Color = StageCompressor,
    val stageCombustor: Color = StageCombustor,
    val stageTurbine: Color = StageTurbine,
    val stageExhaust: Color = StageExhaust,
    val exhaustHot: Color = ExhaustHot,
    val success: Color = StatusSuccess,
    val warning: Color = StatusWarning,
    val danger: Color = StatusDanger,
    val orange: Color = IndustrialOrange,
    val cyan: Color = CyanAccent,
    val electricBlue: Color = ElectricBlue
)

private val DarkExtraColors = TurbineExtraColors(
    isDark = true,
    bgDeep = NavyDeep,
    bgSecondary = NavySecondary,
    cardBg = NavyCard,
    cardElevated = NavyCardElevated,
    border = NavyBorder,
    borderGlow = NavyBorderGlow,
    textMuted = TextMutedDark
)

private val LightExtraColors = TurbineExtraColors(
    isDark = false,
    bgDeep = LightBackground,
    bgSecondary = LightSurfaceVariant,
    cardBg = LightSurface,
    cardElevated = Color(0xFFF8FBFF),
    border = LightBorder,
    borderGlow = ElectricBlue.copy(alpha = 0.45f),
    textMuted = Color(0xFF6B8199)
)

val LocalTurbineColors = staticCompositionLocalOf { DarkExtraColors }

private val DarkColorScheme = darkColorScheme(
    primary = ElectricBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF0E3A6B),
    onPrimaryContainer = Color(0xFFD6EAFF),
    secondary = CyanAccent,
    onSecondary = Color(0xFF04222A),
    secondaryContainer = Color(0xFF0B3B48),
    onSecondaryContainer = Color(0xFFBFF7FF),
    tertiary = IndustrialOrange,
    onTertiary = Color(0xFF2B1600),
    tertiaryContainer = Color(0xFF4C2B07),
    onTertiaryContainer = Color(0xFFFFDFC0),
    background = NavyDeep,
    onBackground = TextPrimaryDark,
    surface = NavySecondary,
    onSurface = TextPrimaryDark,
    surfaceVariant = NavyCard,
    onSurfaceVariant = TextSecondaryDark,
    outline = NavyBorder,
    outlineVariant = NavyBorder.copy(alpha = 0.55f),
    error = StatusDanger,
    onError = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF0D6FE0),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD9EBFF),
    onPrimaryContainer = Color(0xFF052447),
    secondary = Color(0xFF0099AA),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCDEFF4),
    onSecondaryContainer = Color(0xFF00363D),
    tertiary = Color(0xFFD9720D),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFE5CC),
    onTertiaryContainer = Color(0xFF422100),
    background = LightBackground,
    onBackground = TextPrimaryLight,
    surface = LightSurface,
    onSurface = TextPrimaryLight,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = TextSecondaryLight,
    outline = LightBorder,
    outlineVariant = LightBorder.copy(alpha = 0.6f),
    error = Color(0xFFD93030),
    onError = Color.White
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun GasTurbineAcademyTheme(
    darkTheme: Boolean = true,
    fontScale: Float = 1.0f,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extraColors = if (darkTheme) DarkExtraColors else LightExtraColors
    val typography = buildAppTypography(fontScale)

    CompositionLocalProvider(
        LocalTurbineColors provides extraColors,
        LocalLayoutDirection provides LayoutDirection.Rtl
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = AppShapes,
            content = content
        )
    }
}
