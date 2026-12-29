package com.plcoding.habittracker.feature.stats.presentation

import com.plcoding.habittracker.core.domain.habit.Habit
import com.plcoding.habittracker.core.domain.habit.HabitIcon
import com.plcoding.habittracker.core.domain.habit.bestStreak
import com.plcoding.habittracker.core.domain.habit.currentStreak
import java.time.LocalDate

data class HabitStreakUi(
    val id: Long,
    val name: String,
    val icon: HabitIcon,
    val currentStreak: Int,
    val bestStreak: Int
)

fun Habit.toHabitStreakUi(today: LocalDate): HabitStreakUi = HabitStreakUi(
    id = id,
    name = name,
    icon = icon,
    currentStreak = currentStreak(today),
    bestStreak = bestStreak(today)
)
