package com.plcoding.habittracker.feature.today.presentation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object TodayRoute

fun NavGraphBuilder.todayGraph(
    onNavigateToStats: () -> Unit,
    onNavigateToNewHabit: () -> Unit,
    onNavigateToEditHabit: (Long) -> Unit
) {
    composable<TodayRoute> {
        TodayRoot(
            onStatsClick = onNavigateToStats,
            onAddHabitClick = onNavigateToNewHabit,
            onHabitClick = onNavigateToEditHabit
        )
    }
}
