package com.plcoding.habittracker.feature.today.presentation

sealed interface TodayAction {
    data class OnHabitCheckedChange(
        val habitId: Long,
        val isCompleted: Boolean
    ) : TodayAction
}
