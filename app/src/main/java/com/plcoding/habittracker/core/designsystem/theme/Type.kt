@file:OptIn(ExperimentalTextApi::class)

package com.plcoding.habittracker.core.designsystem.theme

import androidx.annotation.FontRes
import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.plcoding.habittracker.R

// The weight axis must be set explicitly, otherwise a variable font renders its default instance.
private fun variableFont(@FontRes resId: Int, weight: FontWeight) = Font(
    resId = resId,
    weight = weight,
    variationSettings = FontVariation.Settings(FontVariation.weight(weight.weight))
)

private val Inter = FontFamily(
    variableFont(R.font.inter_variable, FontWeight.Normal),
    variableFont(R.font.inter_variable, FontWeight.Medium),
    variableFont(R.font.inter_variable, FontWeight.SemiBold),
    variableFont(R.font.inter_variable, FontWeight.Bold)
)

private val Manrope = FontFamily(
    variableFont(R.font.manrope_variable, FontWeight.ExtraBold)
)

private val Baseline = Typography()

private fun TextStyle.manrope() = copy(
    fontFamily = Manrope,
    fontWeight = FontWeight.ExtraBold,
    letterSpacing = 0.sp
)

private fun TextStyle.inter(weight: FontWeight? = fontWeight) = copy(
    fontFamily = Inter,
    fontWeight = weight
)

internal val HabitTrackerTypography = Typography(
    displayLarge = Baseline.displayLarge.manrope(),
    displayMedium = Baseline.displayMedium.manrope(),
    displaySmall = Baseline.displaySmall.manrope(),
    headlineLarge = Baseline.headlineLarge.manrope(),
    // Display, Stat Number
    headlineMedium = Baseline.headlineMedium.manrope().copy(
        fontSize = 26.sp,
        lineHeight = 32.sp
    ),
    headlineSmall = Baseline.headlineSmall.manrope(),
    // Heading
    titleLarge = Baseline.titleLarge.manrope().copy(
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    // Title
    titleMedium = Baseline.titleMedium.inter(FontWeight.SemiBold).copy(
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.sp
    ),
    // Habit name
    titleSmall = Baseline.titleSmall.inter(FontWeight.SemiBold).copy(
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp
    ),
    bodyLarge = Baseline.bodyLarge.inter(),
    // Body
    bodyMedium = Baseline.bodyMedium.inter(FontWeight.Medium).copy(
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp
    ),
    // Empty-state subtitle
    bodySmall = Baseline.bodySmall.inter(FontWeight.Normal).copy(
        fontSize = 13.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.sp
    ),
    // Button
    labelLarge = Baseline.labelLarge.inter(FontWeight.Bold).copy(
        fontSize = 16.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp
    ),
    labelMedium = Baseline.labelMedium.inter(),
    // Caption
    labelSmall = Baseline.labelSmall.inter(FontWeight.Medium).copy(
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 1.sp
    )
)
