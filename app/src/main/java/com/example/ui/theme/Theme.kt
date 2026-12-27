package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage

private val NakshatraLightColorScheme = lightColorScheme(
    primary = TealAccent,
    onPrimary = SurfaceWhite,
    primaryContainer = MintBackground,
    onPrimaryContainer = TealHeaderDeep,
    secondary = GoldPrimary,
    onSecondary = MaroonTitle,
    secondaryContainer = GoldCream,
    onSecondaryContainer = UmberSubtitle,
    tertiary = CrimsonPrimary,
    onTertiary = SurfaceWhite,
    tertiaryContainer = BlushBackground,
    onTertiaryContainer = CrimsonHeader,
    background = MintBackground,
    onBackground = TextPrimaryDark,
    surface = SurfaceWhite,
    onSurface = TextPrimaryDark,
    surfaceVariant = WarmCream,
    onSurfaceVariant = TextSecondaryMuted,
    outline = DividerSubtle
)

val NakshatraShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun NakshatraTheme(
    language: AppLanguage = AppLanguage.KANNADA,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = NakshatraLightColorScheme,
        typography = nakshatraTypography(fontFamilyFor(language)),
        shapes = NakshatraShapes,
        content = content
    )
}
