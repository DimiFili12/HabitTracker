package com.plcoding.habittracker.core.designsystem.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color

// Backgrounds
private val Background = Color(0xFF0F0F15)
private val Surface = Color(0xFF1A1A2E)
private val SurfaceElevated = Color(0xFF252540)
private val SurfaceBright = Color(0xFF2E2E4A)

// Brand
private val Primary = Color(0xFF6C63FF)
private val Secondary = Color(0xFFA855F7)
private val PrimaryLight = Color(0xFF8B7BFF)
private val PrimaryDark = Color(0xFF4A42CC)

// Semantic
private val Success = Color(0xFF34D399)
private val Streak = Color(0xFFF59E0B)
private val Accent = Color(0xFFF472B6)
private val Destructive = Color(0xFFEF4444)

// Text
private val TextPrimary = Color(0xFFFFFFFF)
private val TextSecondary = Color(0xFFB0B0C0)
private val TextTertiary = Color(0xFF666680)
private val Border = Color(0xFF333350)

internal val HabitTrackerColorScheme = darkColorScheme(
    primary = Primary,
    onPrimary = TextPrimary,
    primaryContainer = PrimaryDark,
    onPrimaryContainer = TextPrimary,
    inversePrimary = PrimaryDark,
    secondary = Secondary,
    onSecondary = TextPrimary,
    secondaryContainer = SurfaceElevated,
    onSecondaryContainer = Secondary,
    tertiary = Accent,
    onTertiary = Background,
    tertiaryContainer = SurfaceElevated,
    onTertiaryContainer = Accent,
    error = Destructive,
    onError = TextPrimary,
    errorContainer = SurfaceElevated,
    onErrorContainer = Destructive,
    background = Background,
    onBackground = TextPrimary,
    surface = Surface,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceElevated,
    onSurfaceVariant = TextSecondary,
    surfaceTint = Primary,
    surfaceBright = SurfaceBright,
    surfaceDim = Background,
    surfaceContainerLowest = Background,
    surfaceContainerLow = Surface,
    surfaceContainer = Surface,
    surfaceContainerHigh = SurfaceElevated,
    surfaceContainerHighest = SurfaceElevated,
    inverseSurface = TextPrimary,
    inverseOnSurface = Background,
    outline = Border,
    outlineVariant = Border
)

// Design tokens without a Material 3 role. The app has a single theme, so these are constant.
val ColorScheme.success: Color get() = Success
val ColorScheme.streak: Color get() = Streak
val ColorScheme.primaryLight: Color get() = PrimaryLight
val ColorScheme.textTertiary: Color get() = TextTertiary
