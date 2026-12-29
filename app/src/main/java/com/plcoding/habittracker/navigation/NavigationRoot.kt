package com.plcoding.habittracker.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.plcoding.habittracker.feature.habiteditor.presentation.HabitEditorRoute
import com.plcoding.habittracker.feature.habiteditor.presentation.habitEditorGraph
import com.plcoding.habittracker.feature.stats.presentation.StatsRoute
import com.plcoding.habittracker.feature.stats.presentation.statsGraph
import com.plcoding.habittracker.feature.today.presentation.TodayRoute
import com.plcoding.habittracker.feature.today.presentation.todayGraph

@Composable
fun NavigationRoot(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = TodayRoute,
        modifier = modifier
    ) {
        todayGraph(
            onNavigateToStats = { navController.navigateOnce(StatsRoute) },
            onNavigateToNewHabit = { navController.navigateOnce(HabitEditorRoute()) },
            onNavigateToEditHabit = { navController.navigateOnce(HabitEditorRoute(it)) }
        )
        // Popping by route makes repeated calls harmless, e.g. from double taps.
        statsGraph(
            onNavigateBack = { navController.popBackStack<StatsRoute>(inclusive = true) },
            onNavigateToEditHabit = { navController.navigateOnce(HabitEditorRoute(it)) }
        )
        habitEditorGraph(
            onNavigateBack = { navController.popBackStack<HabitEditorRoute>(inclusive = true) }
        )
    }
}

/** Ignores further taps while a transition is already running. */
private fun <T : Any> NavController.navigateOnce(route: T) {
    val currentState = currentBackStackEntry?.lifecycle?.currentState
    if (currentState == Lifecycle.State.RESUMED) {
        navigate(route)
    }
}
