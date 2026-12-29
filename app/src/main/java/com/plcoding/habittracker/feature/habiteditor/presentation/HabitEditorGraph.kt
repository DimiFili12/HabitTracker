package com.plcoding.habittracker.feature.habiteditor.presentation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

/** Creates a new habit if [habitId] is null. */
@Serializable
data class HabitEditorRoute(val habitId: Long? = null)

fun NavGraphBuilder.habitEditorGraph(onNavigateBack: () -> Unit) {
    composable<HabitEditorRoute> {
        HabitEditorRoot(onNavigateBack = onNavigateBack)
    }
}
