package com.plcoding.habittracker.feature.today.presentation

import com.plcoding.habittracker.core.domain.habit.Habit
import com.plcoding.habittracker.core.domain.habit.HabitIcon
import com.plcoding.habittracker.core.domain.habit.currentStreak
import com.plcoding.habittracker.core.domain.habit.isCompletedOn
import java.time.LocalDate

data class TodayHabitUi(
    val id: Long,
    val name: String,
    val icon: HabitIcon,
    val streak: Int,
    val isCompleted: Boolean
)

fun Habit.toTodayHabitUi(today: LocalDate): TodayHabitUi = TodayHabitUi(
    id = id,
    name = name,
    icon = icon,
    streak = currentStreak(today),
    isCompleted = isCompletedOn(today)
)
