package com.plcoding.habittracker.feature.habiteditor.presentation

import androidx.compose.runtime.Stable

const val MAX_NAME_LENGTH = 50

@Stable
data class HabitEditorState(
    val isEditMode: Boolean = false,
    val isLoading: Boolean = false,
    val form: HabitForm = HabitForm(),
    val initialForm: HabitForm = HabitForm(),
    val isNameTouched: Boolean = false,
    val isIconPickerOpen: Boolean = true,
    /** True while saving or deleting, and stays true once that succeeded. */
    val isSubmitting: Boolean = false,
    val dialog: HabitEditorDialog? = null
) {
    val hasNameError: Boolean
        get() = isNameTouched && form.name.isBlank()

    val hasDaysError: Boolean
        get() = form.days.isEmpty()

    val canSave: Boolean
        get() = form.name.isNotBlank() && form.days.isNotEmpty() && !isLoading && !isSubmitting

    val hasUnsavedChanges: Boolean
        get() = form.copy(name = form.name.trim()) != initialForm
}

enum class HabitEditorDialog {
    DISCARD_CHANGES,
    DELETE_HABIT
}
