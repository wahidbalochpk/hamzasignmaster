package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val StudioDarkColorScheme = darkColorScheme(
    primary = IlluminatedGold,
    onPrimary = OnGoldDark,
    primaryContainer = DeepBurnishedGold,
    onPrimaryContainer = WarmAmberGlow,
    secondary = NeonCyanAccent,
    onSecondary = ObsidianVoid,
    secondaryContainer = DeepCyanContainer,
    onSecondaryContainer = OnCyanLight,
    tertiary = WhatsAppGreen,
    onTertiary = WhatsAppGreenDark,
    background = ObsidianVoid,
    onBackground = CrispAlabaster,
    surface = AtelierSlate,
    onSurface = CrispAlabaster,
    surfaceVariant = ElevatedGraphite,
    onSurfaceVariant = MutedSilver,
    surfaceContainerLowest = ObsidianVoid,
    surfaceContainerLow = AtelierSlate,
    surfaceContainer = ElevatedGraphite,
    surfaceContainerHigh = SurfaceHighlight,
    outline = SubtleBorder,
    outlineVariant = Color(0xFF232B3A),
    error = ErrorCrimson,
    onError = ObsidianVoid,
    errorContainer = ErrorContainerDark,
    onErrorContainer = Color(0xFFFFDAD6)
)

private val StudioLightColorScheme = lightColorScheme(
    primary = BurnishedGoldLight,
    onPrimary = Color.White,
    primaryContainer = GoldTintContainer,
    onPrimaryContainer = Color(0xFF342000),
    secondary = Color(0xFF0284C7),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD8F0FF),
    onSecondaryContainer = Color(0xFF002438),
    tertiary = Color(0xFF15803D),
    onTertiary = Color.White,
    background = WarmIvory,
    onBackground = DeepCharcoalInk,
    surface = Color.White,
    onSurface = DeepCharcoalInk,
    surfaceVariant = SoftStone,
    onSurfaceVariant = SlateSecondaryInk,
    outline = LightBorder
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun HamzaSignMasterTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) StudioDarkColorScheme else StudioLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = AppShapes,
        content = content
    )
}
