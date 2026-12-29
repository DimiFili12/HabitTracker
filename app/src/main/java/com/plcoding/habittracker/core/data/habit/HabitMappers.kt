package com.plcoding.habittracker.core.data.habit

import com.plcoding.habittracker.core.database.entity.HabitScheduleEntity
import com.plcoding.habittracker.core.database.entity.HabitWithHistory
import com.plcoding.habittracker.core.domain.habit.Habit
import com.plcoding.habittracker.core.domain.habit.HabitIcon
import com.plcoding.habittracker.core.domain.habit.HabitSchedule
import java.time.DayOfWeek

fun HabitWithHistory.toHabit(): Habit = Habit(
    id = habit.id,
    name = habit.name,
    icon = HabitIcon.entries.find { it.id == habit.icon } ?: HabitIcon.RUN,
    createdDate = habit.createdDate,
    schedules = schedules
        .sortedBy { it.effectiveFrom }
        .map { it.toHabitSchedule() },
    completedDates = completions.mapTo(mutableSetOf()) { it.date }
)

fun HabitScheduleEntity.toHabitSchedule(): HabitSchedule = HabitSchedule(
    effectiveFrom = effectiveFrom,
    days = buildSet {
        if (monday) add(DayOfWeek.MONDAY)
        if (tuesday) add(DayOfWeek.TUESDAY)
        if (wednesday) add(DayOfWeek.WEDNESDAY)
        if (thursday) add(DayOfWeek.THURSDAY)
        if (friday) add(DayOfWeek.FRIDAY)
        if (saturday) add(DayOfWeek.SATURDAY)
        if (sunday) add(DayOfWeek.SUNDAY)
    }
)

fun HabitSchedule.toHabitScheduleEntity(habitId: Long): HabitScheduleEntity = HabitScheduleEntity(
    habitId = habitId,
    effectiveFrom = effectiveFrom,
    monday = DayOfWeek.MONDAY in days,
    tuesday = DayOfWeek.TUESDAY in days,
    wednesday = DayOfWeek.WEDNESDAY in days,
    thursday = DayOfWeek.THURSDAY in days,
    friday = DayOfWeek.FRIDAY in days,
    saturday = DayOfWeek.SATURDAY in days,
    sunday = DayOfWeek.SUNDAY in days
)
