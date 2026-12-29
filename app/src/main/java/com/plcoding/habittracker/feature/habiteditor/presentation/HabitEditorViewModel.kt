package com.plcoding.habittracker.feature.habiteditor.presentation

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.plcoding.habittracker.core.domain.habit.HabitLocalDataSource
import com.plcoding.habittracker.core.domain.util.DataError
import com.plcoding.habittracker.core.domain.util.EmptyResult
import com.plcoding.habittracker.core.domain.util.onFailure
import com.plcoding.habittracker.core.domain.util.onSuccess
import com.plcoding.habittracker.core.presentation.util.toUiText
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate

class HabitEditorViewModel(
    private val savedStateHandle: SavedStateHandle,
    private val habitDataSource: HabitLocalDataSource
) : ViewModel() {

    private val habitId = savedStateHandle.toRoute<HabitEditorRoute>().habitId

    private val _state = MutableStateFlow(restoreState() ?: createInitialState())
    val state = _state.asStateFlow()

    private val _events = Channel<HabitEditorEvent>()
    val events = _events.receiveAsFlow()

    init {
        if (habitId != null && state.value.isLoading) {
            loadHabit(habitId)
        }
    }

    fun onAction(action: HabitEditorAction) {
        when (action) {
            HabitEditorAction.OnIconPickerToggle ->
                updateInput { it.copy(isIconPickerOpen = !it.isIconPickerOpen) }
            is HabitEditorAction.OnIconSelect -> updateInput {
                it.copy(form = it.form.copy(icon = action.icon), isIconPickerOpen = false)
            }
            is HabitEditorAction.OnNameChange -> updateInput {
                val name = limitInput(
                    old = it.form.name,
                    new = action.name.replace('\n', ' '),
                    maxLength = MAX_NAME_LENGTH
                )
                it.copy(form = it.form.copy(name = name), isNameTouched = true)
            }
            HabitEditorAction.OnNameFocusLost -> updateInput { it.copy(isNameTouched = true) }
            is HabitEditorAction.OnDayToggle -> updateInput {
                val days = it.form.days
                val newDays = if (action.day in days) days - action.day else days + action.day
                it.copy(form = it.form.copy(days = newDays))
            }
            HabitEditorAction.OnSaveClick -> save()
            HabitEditorAction.OnDeleteClick ->
                _state.update { it.copy(dialog = HabitEditorDialog.DELETE_HABIT) }
            HabitEditorAction.OnDeleteConfirm -> delete()
            HabitEditorAction.OnBackWithUnsavedChanges ->
                _state.update { it.copy(dialog = HabitEditorDialog.DISCARD_CHANGES) }
            HabitEditorAction.OnDialogDismiss -> _state.update { it.copy(dialog = null) }
        }
    }

    private fun loadHabit(id: Long) {
        viewModelScope.launch {
            habitDataSource.getHabit(id)
                .onSuccess { habit ->
                    val form = habit.toHabitForm()
                    updateInput { it.copy(isLoading = false, form = form, initialForm = form) }
                }
                .onFailure { _events.send(HabitEditorEvent.ShowSnackbar(it.toUiText())) }
        }
    }

    private fun save() {
        if (!state.value.canSave) return
        val form = state.value.form
        val name = form.name.trim()
        val today = LocalDate.now()
        submit {
            if (habitId == null) {
                habitDataSource.createHabit(name, form.icon, form.days, today)
            } else {
                habitDataSource.updateHabit(habitId, name, form.icon, form.days, today)
            }
        }
    }

    private fun delete() {
        if (habitId == null || state.value.isSubmitting) return
        submit { habitDataSource.deleteHabit(habitId) }
    }

    private fun submit(request: suspend () -> EmptyResult<DataError.Local>) {
        _state.update { it.copy(isSubmitting = true, dialog = null) }
        viewModelScope.launch {
            request()
                .onSuccess { _events.send(HabitEditorEvent.Finished) }
                .onFailure { error ->
                    _state.update { it.copy(isSubmitting = false) }
                    _events.send(HabitEditorEvent.ShowSnackbar(error.toUiText()))
                }
        }
    }

    /** Updates everything that has to survive process death. */
    private fun updateInput(transform: (HabitEditorState) -> HabitEditorState) {
        _state.update(transform)
        with(state.value) {
            savedStateHandle[KEY_FORM] = form.toBundle()
            savedStateHandle[KEY_INITIAL_FORM] = initialForm.toBundle()
            savedStateHandle[KEY_NAME_TOUCHED] = isNameTouched
            savedStateHandle[KEY_ICON_PICKER_OPEN] = isIconPickerOpen
        }
    }

    private fun createInitialState() = HabitEditorState(
        isEditMode = habitId != null,
        isLoading = habitId != null,
        isIconPickerOpen = habitId == null
    )

    private fun restoreState(): HabitEditorState? {
        val form = savedStateHandle.get<Bundle>(KEY_FORM) ?: return null
        val initialForm = savedStateHandle.get<Bundle>(KEY_INITIAL_FORM) ?: return null
        return HabitEditorState(
            isEditMode = habitId != null,
            form = form.toHabitForm(),
            initialForm = initialForm.toHabitForm(),
            isNameTouched = savedStateHandle[KEY_NAME_TOUCHED] ?: false,
            isIconPickerOpen = savedStateHandle[KEY_ICON_PICKER_OPEN] ?: false
        )
    }

    private companion object {
        const val KEY_FORM = "form"
        const val KEY_INITIAL_FORM = "initial_form"
        const val KEY_NAME_TOUCHED = "name_touched"
        const val KEY_ICON_PICKER_OPEN = "icon_picker_open"
    }
}
