package com.plcoding.habittracker.feature.today.presentation

import androidx.compose.runtime.Stable

@Stable
data class TodayState(
    val formattedDate: String = "",
    val content: TodayContent = TodayContent.Loading
)

sealed interface TodayContent {
    data object Loading : TodayContent
    data object NoHabits : TodayContent
    data object RestDay : TodayContent

    @Stable
    data class Habits(
        val habits: List<TodayHabitUi>,
        val completedCount: Int,
        val progress: Float
    ) : TodayContent
}
