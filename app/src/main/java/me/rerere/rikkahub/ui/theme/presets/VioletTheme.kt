package me.rerere.rikkahub.ui.theme.presets

import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import me.rerere.rikkahub.R
import me.rerere.rikkahub.ui.theme.PresetTheme

// 华灯·影：冷紫色主题。编译期定死，不受动态取色、主题设置、颜色覆盖影响。
val VioletThemePreset by lazy {
    PresetTheme(
        id = "violet",
        name = { Text("冷紫") },
        standardLight = lightScheme,
        standardDark = darkScheme,
    )
}

private val primaryLight = Color(0xFF6B4CB8)
private val onPrimaryLight = Color(0xFFFFFFFF)
private val primaryContainerLight = Color(0xFFE8DDFF)
private val onPrimaryContainerLight = Color(0xFF22005D)
private val secondaryLight = Color(0xFF625B71)
private val onSecondaryLight = Color(0xFFFFFFFF)
private val secondaryContainerLight = Color(0xFFE8DEF8)
private val onSecondaryContainerLight = Color(0xFF1E192B)
private val tertiaryLight = Color(0xFF7D5260)
private val onTertiaryLight = Color(0xFFFFFFFF)
private val tertiaryContainerLight = Color(0xFFFFD8E4)
private val onTertiaryContainerLight = Color(0xFF31111D)
private val errorLight = Color(0xFFBA1A1A)
private val onErrorLight = Color(0xFFFFFFFF)
private val errorContainerLight = Color(0xFFFFDAD6)
private val onErrorContainerLight = Color(0xFF410002)
private val backgroundLight = Color(0xFFFBF8FF)
private val onBackgroundLight = Color(0xFF1B1B21)
private val surfaceLight = Color(0xFFFBF8FF)
private val onSurfaceLight = Color(0xFF1B1B21)
private val surfaceVariantLight = Color(0xFFE7E0EC)
private val onSurfaceVariantLight = Color(0xFF49454F)
private val outlineLight = Color(0xFF79747E)
private val outlineVariantLight = Color(0xFFCAC4D0)
private val scrimLight = Color(0xFF000000)
private val inverseSurfaceLight = Color(0xFF303038)
private val inverseOnSurfaceLight = Color(0xFFF4EFF4)
private val inversePrimaryLight = Color(0xFFCFBDFF)
private val surfaceDimLight = Color(0xFFDCD8E3)
private val surfaceBrightLight = Color(0xFFFBF8FF)
private val surfaceContainerLowestLight = Color(0xFFFFFFFF)
private val surfaceContainerLowLight = Color(0xFFF5F2FA)
private val surfaceContainerLight = Color(0xFFEFEDF4)
private val surfaceContainerHighLight = Color(0xFFEAE7EF)
private val surfaceContainerHighestLight = Color(0xFFE4E1E9)

private val lightScheme = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    inversePrimary = inversePrimaryLight,
    surfaceDim = surfaceDimLight,
    surfaceBright = surfaceBrightLight,
    surfaceContainerLowest = surfaceContainerLowestLight,
    surfaceContainerLow = surfaceContainerLowLight,
    surfaceContainer = surfaceContainerLight,
    surfaceContainerHigh = surfaceContainerHighLight,
    surfaceContainerHighest = surfaceContainerHighestLight,
)

private val primaryDark = Color(0xFFCFBDFF)
private val onPrimaryDark = Color(0xFF3A1E80)
private val primaryContainerDark = Color(0xFF52379B)
private val onPrimaryContainerDark = Color(0xFFE8DDFF)
private val secondaryDark = Color(0xFFCCC2DC)
private val onSecondaryDark = Color(0xFF332D41)
private val secondaryContainerDark = Color(0xFF4A4458)
private val onSecondaryContainerDark = Color(0xFFE8DEF8)
private val tertiaryDark = Color(0xFFEFB8C8)
private val onTertiaryDark = Color(0xFF492532)
private val tertiaryContainerDark = Color(0xFF633B48)
private val onTertiaryContainerDark = Color(0xFFFFD8E4)
private val errorDark = Color(0xFFFFB4AB)
private val onErrorDark = Color(0xFF690005)
private val errorContainerDark = Color(0xFF93000A)
private val onErrorContainerDark = Color(0xFFFFDAD6)
private val backgroundDark = Color(0xFF131019)
private val onBackgroundDark = Color(0xFFE8E2F0)
private val surfaceDark = Color(0xFF131019)
private val onSurfaceDark = Color(0xFFE8E2F0)
private val surfaceVariantDark = Color(0xFF494551)
private val onSurfaceVariantDark = Color(0xFFCBC4D6)
private val outlineDark = Color(0xFF95909F)
private val outlineVariantDark = Color(0xFF494551)
private val scrimDark = Color(0xFF000000)
private val inverseSurfaceDark = Color(0xFFE8E2F0)
private val inverseOnSurfaceDark = Color(0xFF302C38)
private val inversePrimaryDark = Color(0xFF6B4CB8)
private val surfaceDimDark = Color(0xFF131019)
private val surfaceBrightDark = Color(0xFF39343F)
private val surfaceContainerLowestDark = Color(0xFF0E0B13)
private val surfaceContainerLowDark = Color(0xFF1B1822)
private val surfaceContainerDark = Color(0xFF1F1C27)
private val surfaceContainerHighDark = Color(0xFF2A2632)
private val surfaceContainerHighestDark = Color(0xFF34303C)

private val darkScheme = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    onTertiaryContainer = onTertiaryContainerDark,
    error = errorDark,
    onError = onErrorDark,
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
    scrim = scrimDark,
    inverseSurface = inverseSurfaceDark,
    inverseOnSurface = inverseOnSurfaceDark,
    inversePrimary = inversePrimaryDark,
    surfaceDim = surfaceDimDark,
    surfaceBright = surfaceBrightDark,
    surfaceContainerLowest = surfaceContainerLowestDark,
    surfaceContainerLow = surfaceContainerLowDark,
    surfaceContainer = surfaceContainerDark,
    surfaceContainerHigh = surfaceContainerHighDark,
    surfaceContainerHighest = surfaceContainerHighestDark,
)
