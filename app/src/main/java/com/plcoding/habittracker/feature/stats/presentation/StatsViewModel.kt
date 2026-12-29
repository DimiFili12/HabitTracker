package com.plcoding.habittracker.feature.stats.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.plcoding.habittracker.core.domain.habit.Habit
import com.plcoding.habittracker.core.domain.habit.HabitLocalDataSource
import com.plcoding.habittracker.core.domain.habit.bestStreak
import com.plcoding.habittracker.core.domain.habit.weekProgress
import com.plcoding.habittracker.core.presentation.util.observeCurrentDate
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import java.time.LocalDate

class StatsViewModel(
    habitDataSource: HabitLocalDataSource
) : ViewModel() {

    val state = combine(
        observeCurrentDate(),
        habitDataSource.observeHabits()
    ) { today, habits -> habits.toStatsState(today) }
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000L), StatsState())

    private fun List<Habit>.toStatsState(today: LocalDate): StatsState = StatsState(
        isLoading = false,
        weekPercent = weekProgress(today).percent,
        bestStreak = bestStreak(today),
        activeCount = size,
        heatmapWeeks = toHeatmapWeeks(today),
        streaks = map { it.toHabitStreakUi(today) }
    )
}
