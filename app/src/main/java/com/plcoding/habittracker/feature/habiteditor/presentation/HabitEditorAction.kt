package com.plcoding.habittracker.feature.habiteditor.presentation

import com.plcoding.habittracker.core.domain.habit.HabitIcon
import java.time.DayOfWeek

sealed interface HabitEditorAction {
    data object OnIconPickerToggle : HabitEditorAction
    data class OnIconSelect(val icon: HabitIcon) : HabitEditorAction
    data class OnNameChange(val name: String) : HabitEditorAction
    data object OnNameFocusLost : HabitEditorAction
    data class OnDayToggle(val day: DayOfWeek) : HabitEditorAction
    data object OnSaveClick : HabitEditorAction
    data object OnDeleteClick : HabitEditorAction
    data object OnDeleteConfirm : HabitEditorAction
    data object OnBackWithUnsavedChanges : HabitEditorAction
    data object OnDialogDismiss : HabitEditorAction
}
