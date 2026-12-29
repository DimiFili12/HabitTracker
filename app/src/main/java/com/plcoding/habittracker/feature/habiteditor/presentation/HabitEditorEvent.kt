package com.plcoding.habittracker.feature.habiteditor.presentation

import com.plcoding.habittracker.core.presentation.util.UiText

sealed interface HabitEditorEvent {
    /** The habit was saved or deleted. */
    data object Finished : HabitEditorEvent
    data class ShowSnackbar(val message: UiText) : HabitEditorEvent
}
