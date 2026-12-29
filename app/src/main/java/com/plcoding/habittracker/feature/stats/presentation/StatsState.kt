package com.plcoding.habittracker.feature.stats.presentation

import androidx.compose.runtime.Stable

@Stable
data class StatsState(
    val isLoading: Boolean = true,
    val weekPercent: Int = 0,
    val bestStreak: Int = 0,
    val activeCount: Int = 0,
    val heatmapWeeks: List<List<HeatmapDayUi>> = emptyList(),
    val streaks: List<HabitStreakUi> = emptyList()
)
