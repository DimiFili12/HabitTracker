package com.plcoding.habittracker.core.domain.habit

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters

data class HabitProgress(
    val completed: Int,
    val scheduled: Int
) {
    val ratio: Float
        get() = if (scheduled == 0) 0f else completed.toFloat() / scheduled

    /** Rounded down, so that 100 always means that nothing was missed. */
    val percent: Int
        get() = if (scheduled == 0) 0 else completed * 100 / scheduled
}

fun Habit.isScheduledOn(date: LocalDate): Boolean {
    if (date < createdDate) return false
    val schedule = schedules.lastOrNull { it.effectiveFrom <= date } ?: return false
    return date.dayOfWeek in schedule.days
}

fun Habit.isCompletedOn(date: LocalDate): Boolean = date in completedDates

/** An open [today] neither extends nor breaks the streak. */
fun Habit.currentStreak(today: LocalDate): Int {
    return datesBackFrom(today)
        .filter { isScheduledOn(it) }
        .dropWhile { it == today && !isCompletedOn(it) }
        .takeWhile { isCompletedOn(it) }
        .count()
}

fun Habit.bestStreak(today: LocalDate): Int {
    var best = 0
    var running = 0
    datesBackFrom(today)
        .filter { isScheduledOn(it) }
        .forEach { date ->
            running = if (isCompletedOn(date)) running + 1 else 0
            best = maxOf(best, running)
        }
    return best
}

fun List<Habit>.bestStreak(today: LocalDate): Int = maxOfOrNull { it.bestStreak(today) } ?: 0

fun List<Habit>.dayProgress(date: LocalDate): HabitProgress {
    val scheduled = filter { it.isScheduledOn(date) }
    return HabitProgress(
        completed = scheduled.count { it.isCompletedOn(date) },
        scheduled = scheduled.size
    )
}

/** Covers Monday through [today]; the rest of the week is not counted. */
fun List<Habit>.weekProgress(today: LocalDate): HabitProgress {
    val monday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
    val days = generateSequence(monday) { it.plusDays(1) }
        .takeWhile { it <= today }
        .map { dayProgress(it) }
        .toList()
    return HabitProgress(
        completed = days.sumOf { it.completed },
        scheduled = days.sumOf { it.scheduled }
    )
}

private fun Habit.datesBackFrom(today: LocalDate): Sequence<LocalDate> {
    return generateSequence(today) { it.minusDays(1) }
        .takeWhile { it >= createdDate }
}
