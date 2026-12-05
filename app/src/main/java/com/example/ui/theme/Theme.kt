package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val SikhakxyDarkColorScheme = darkColorScheme(
    primary = ElectricMagenta,
    onPrimary = PureStardust,
    primaryContainer = DeepCrimsonRose,
    onPrimaryContainer = PureStardust,
    secondary = ChampagneGold,
    onSecondary = MidnightObsidian,
    secondaryContainer = GlassCardElevated,
    onSecondaryContainer = SoftGold,
    tertiary = AmethystGlow,
    onTertiary = PureStardust,
    background = MidnightObsidian,
    onBackground = PureStardust,
    surface = VelvetNight,
    onSurface = PureStardust,
    surfaceVariant = GlassCardSurface,
    onSurfaceVariant = MutedLavender,
    outline = SubtleOutline,
    outlineVariant = GlassCardElevated,
)

private val SikhakxyShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(36.dp),
)

@Composable
fun SikhakxyTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = SikhakxyDarkColorScheme,
        typography = SikhakxyTypography,
        shapes = SikhakxyShapes,
        content = content,
    )
}
