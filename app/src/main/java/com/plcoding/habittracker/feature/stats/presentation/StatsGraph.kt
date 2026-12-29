package com.plcoding.habittracker.feature.stats.presentation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object StatsRoute

fun NavGraphBuilder.statsGraph(
    onNavigateBack: () -> Unit,
    onNavigateToEditHabit: (Long) -> Unit
) {
    composable<StatsRoute> {
        StatsRoot(
            onBackClick = onNavigateBack,
            onHabitClick = onNavigateToEditHabit
        )
    }
}
