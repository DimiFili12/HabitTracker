package com.plcoding.habittracker.core.domain.habit

import java.time.DayOfWeek
import java.time.LocalDate

/** [schedules] holds every schedule the habit has had, sorted by [HabitSchedule.effectiveFrom]. */
data class Habit(
    val id: Long,
    val name: String,
    val icon: HabitIcon,
    val createdDate: LocalDate,
    val schedules: List<HabitSchedule>,
    val completedDates: Set<LocalDate>
) {
    val currentDays: Set<DayOfWeek>
        get() = schedules.lastOrNull()?.days.orEmpty()
}

data class HabitSchedule(
    val effectiveFrom: LocalDate,
    val days: Set<DayOfWeek>
)
