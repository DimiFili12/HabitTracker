package com.plcoding.habittracker.feature.stats.presentation

import com.plcoding.habittracker.core.domain.habit.Habit
import com.plcoding.habittracker.core.domain.habit.dayProgress
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.TemporalAdjusters
import java.util.Locale

data class HeatmapDayUi(
    val formattedDate: String,
    val isToday: Boolean,
    val status: HeatmapDayStatus
)

sealed interface HeatmapDayStatus {
    data object Future : HeatmapDayStatus
    data object Unscheduled : HeatmapDayStatus
    data class Scheduled(val ratio: Float, val percent: Int) : HeatmapDayStatus
}

private const val WEEK_COUNT = 4
private const val DAYS_PER_WEEK = 7
private val DateFormatter = DateTimeFormatter.ofPattern("MMMM d", Locale.ENGLISH)

/** The last four Monday-to-Sunday weeks, ending with the one that contains [today]. */
fun List<Habit>.toHeatmapWeeks(today: LocalDate): List<List<HeatmapDayUi>> {
    val firstMonday = today
        .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
        .minusWeeks(WEEK_COUNT - 1L)
    return List(WEEK_COUNT * DAYS_PER_WEEK) { firstMonday.plusDays(it.toLong()) }
        .map { toHeatmapDayUi(date = it, today = today) }
        .chunked(DAYS_PER_WEEK)
}

private fun List<Habit>.toHeatmapDayUi(date: LocalDate, today: LocalDate): HeatmapDayUi {
    val progress = dayProgress(date)
    return HeatmapDayUi(
        formattedDate = DateFormatter.format(date),
        isToday = date == today,
        status = when {
            date > today -> HeatmapDayStatus.Future
            progress.scheduled == 0 -> HeatmapDayStatus.Unscheduled
            else -> HeatmapDayStatus.Scheduled(progress.ratio, progress.percent)
        }
    )
}
