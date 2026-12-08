@file:Suppress("unused")

package tokens

import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape

/**
 * Reference Jetpack Compose adapter for Quiet Neumorphism v1.1.
 *
 * Canonical values: tokens/ui-tokens.json
 * Keep this adapter aligned with that JSON file when values change.
 * Copy into the adopting app's design-system module and adjust the package.
 *
 * Dynamic colour is intentionally not used here: Washi and Moonlit Ink are
 * fixed brand themes. A product may offer dynamic colour separately as an
 * explicit opt-in, but it must not silently override these schemes.
 */

val QuietWashiColorScheme: ColorScheme = lightColorScheme(
    primary = Color(0xFF8C4550),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFEBD5D2),
    onPrimaryContainer = Color(0xFF42232A),
    secondary = Color(0xFF6C625C),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE7E0D7),
    onSecondaryContainer = Color(0xFF4B433F),
    tertiary = Color(0xFF526C5B),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFDDE7DD),
    onTertiaryContainer = Color(0xFF24352C),
    error = Color(0xFF984E4E),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFF5DEDC),
    onErrorContainer = Color(0xFF5C2525),
    background = Color(0xFFF1EDE3),
    onBackground = Color(0xFF343333),
    surface = Color(0xFFF7F3EB),
    onSurface = Color(0xFF343333),
    surfaceVariant = Color(0xFFE7E0D7),
    onSurfaceVariant = Color(0xFF4B433F),
    outline = Color(0xFF756D66),
    outlineVariant = Color(0xFFC9C0B5),
    scrim = Color(0xFF000000),
    inverseSurface = Color(0xFF343333),
    inverseOnSurface = Color(0xFFF1EDE3),
    inversePrimary = Color(0xFFE6B9BE),
    surfaceDim = Color(0xFFE7E0D7),
    surfaceBright = Color(0xFFFAF7F0),
    surfaceContainerLowest = Color(0xFFFCFAF5),
    surfaceContainerLow = Color(0xFFF7F3EB),
    surfaceContainer = Color(0xFFF1EDE3),
    surfaceContainerHigh = Color(0xFFECE5DC),
    surfaceContainerHighest = Color(0xFFE7E0D7),
)

val QuietMoonlitInkColorScheme: ColorScheme = darkColorScheme(
    primary = Color(0xFFD9A2A5),
    onPrimary = Color(0xFF38232A),
    primaryContainer = Color(0xFF75444D),
    onPrimaryContainer = Color(0xFFF7E5E3),
    secondary = Color(0xFFC7B9B2),
    onSecondary = Color(0xFF302B29),
    secondaryContainer = Color(0xFF514744),
    onSecondaryContainer = Color(0xFFF0E8E2),
    tertiary = Color(0xFFA8B8AA),
    onTertiary = Color(0xFF26342C),
    tertiaryContainer = Color(0xFF46584A),
    onTertiaryContainer = Color(0xFFE0E9DF),
    error = Color(0xFFD08A86),
    onError = Color(0xFF351D1D),
    errorContainer = Color(0xFF713D3A),
    onErrorContainer = Color(0xFFFFE3DE),
    background = Color(0xFF201E1E),
    onBackground = Color(0xFFE9E1D9),
    surface = Color(0xFF292626),
    onSurface = Color(0xFFE9E1D9),
    surfaceVariant = Color(0xFF403A3A),
    onSurfaceVariant = Color(0xFFE5DAD6),
    outline = Color(0xFFB3A6A0),
    outlineVariant = Color(0xFF524B49),
    scrim = Color(0xFF000000),
    inverseSurface = Color(0xFFE9E1D9),
    inverseOnSurface = Color(0xFF34302F),
    inversePrimary = Color(0xFF8C4550),
    surfaceDim = Color(0xFF201E1E),
    surfaceBright = Color(0xFF3B3535),
    surfaceContainerLowest = Color(0xFF252222),
    surfaceContainerLow = Color(0xFF292626),
    surfaceContainer = Color(0xFF302B2B),
    surfaceContainerHigh = Color(0xFF373131),
    surfaceContainerHighest = Color(0xFF403A3A),
)

val QuietShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

val QuietTypography: Typography = Typography(
    displayLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 36.sp,
        lineHeight = 44.sp,
        letterSpacing = (-0.5).sp,
    ),
    headlineLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 30.sp,
        lineHeight = 38.sp,
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 26.sp,
        lineHeight = 34.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 22.sp,
        lineHeight = 28.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 24.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    ),
)

/**
 * Shared size, rhythm and timing adapters. Prefer these values in shared
 * components instead of embedding dimensions in individual feature screens.
 */
object QuietSpacing {
    val x1 = 4.dp
    val x2 = 8.dp
    val x3 = 12.dp
    val x4 = 16.dp
    val x6 = 24.dp
    val x8 = 32.dp
    val x12 = 48.dp
    val x16 = 64.dp
}

object QuietRadii {
    val small = 8.dp
    val medium = 12.dp
    val large = 16.dp
    val extraLarge = 20.dp
    val dialog = 24.dp
}

object QuietComponentMetrics {
    val minimumTouchTarget = 48.dp
    val cardPadding = 16.dp
    val largePanelPadding = 24.dp
    val buttonMinHeight = 48.dp
    val buttonHorizontalPadding = 20.dp
    val inputMinHeight = 52.dp
    val inputHorizontalPadding = 16.dp
    val listRowMinHeight = 56.dp
    val listRowHorizontalPadding = 16.dp
    val listRowVerticalPadding = 12.dp
    val smallAvatar = 40.dp
    val standardAvatar = 48.dp
    val iconGlyph = 24.dp
    val callControlVisualDiameter = 64.dp
}

object QuietElevation {
    val flat = 0.dp
    val raised = 2.dp
    val raisedStrong = 4.dp
}

object QuietMotion {
    const val fastMillis = 120
    const val standardMillis = 180
    const val panelMillis = 240
}

data class QuietStatusColors(
    val success: Color,
    val onSuccess: Color,
    val warning: Color,
    val onWarning: Color,
    val danger: Color,
    val onDanger: Color,
)

val QuietWashiStatusColors = QuietStatusColors(
    success = Color(0xFF526C5B),
    onSuccess = Color(0xFFFFFFFF),
    warning = Color(0xFF8B672F),
    onWarning = Color(0xFFFFFFFF),
    danger = Color(0xFF984E4E),
    onDanger = Color(0xFFFFFFFF),
)

val QuietMoonlitInkStatusColors = QuietStatusColors(
    success = Color(0xFF91B99A),
    onSuccess = Color(0xFF1E3025),
    warning = Color(0xFFC6A16B),
    onWarning = Color(0xFF302719),
    danger = Color(0xFFD08A86),
    onDanger = Color(0xFF351D1D),
)

/**
 * Example use in an existing Material 3 theme:
 *
 * MaterialTheme(
 *     colorScheme = if (darkTheme) QuietMoonlitInkColorScheme else QuietWashiColorScheme,
 *     typography = QuietTypography,
 *     shapes = QuietShapes,
 *     content = content
 * )
 *
 * Keep existing app theme preference persistence and system-theme observation.
 */
