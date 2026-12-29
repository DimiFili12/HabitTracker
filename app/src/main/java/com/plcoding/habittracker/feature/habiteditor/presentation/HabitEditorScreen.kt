package com.plcoding.habittracker.feature.habiteditor.presentation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.plcoding.habittracker.R
import com.plcoding.habittracker.core.designsystem.components.AppButton
import com.plcoding.habittracker.core.designsystem.components.AppConfirmationDialog
import com.plcoding.habittracker.core.designsystem.components.AppScaffold
import com.plcoding.habittracker.core.designsystem.components.AppTextButton
import com.plcoding.habittracker.core.designsystem.components.AppTextField
import com.plcoding.habittracker.core.designsystem.components.AppTopBar
import com.plcoding.habittracker.core.designsystem.components.layouts.AppAdaptiveTwoPaneLayout
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.util.and
import com.plcoding.habittracker.core.domain.habit.HabitIcon
import com.plcoding.habittracker.core.presentation.util.ObserveAsEvents
import com.plcoding.habittracker.feature.habiteditor.presentation.components.DayPicker
import com.plcoding.habittracker.feature.habiteditor.presentation.components.IconPicker
import com.plcoding.habittracker.feature.habiteditor.presentation.components.SelectedIcon
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@Composable
fun HabitEditorRoot(
    onNavigateBack: () -> Unit,
    viewModel: HabitEditorViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            HabitEditorEvent.Finished -> onNavigateBack()
            is HabitEditorEvent.ShowSnackbar -> scope.launch {
                snackbarHostState.showSnackbar(event.message.asString(context))
            }
        }
    }

    HabitEditorScreen(
        state = state,
        onAction = viewModel::onAction,
        onNavigateBack = onNavigateBack,
        snackbarHostState = snackbarHostState
    )
}

@Composable
fun HabitEditorScreen(
    state: HabitEditorState,
    onAction: (HabitEditorAction) -> Unit,
    onNavigateBack: () -> Unit,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() }
) {
    val onBackWithUnsavedChanges = { onAction(HabitEditorAction.OnBackWithUnsavedChanges) }
    BackHandler(enabled = state.hasUnsavedChanges, onBack = onBackWithUnsavedChanges)

    AppScaffold(
        topBar = {
            AppTopBar(
                title = stringResource(
                    if (state.isEditMode) R.string.edit_habit_title else R.string.new_habit_title
                ),
                onBackClick = if (state.hasUnsavedChanges) onBackWithUnsavedChanges else onNavigateBack
            )
        },
        snackbarHostState = snackbarHostState
    ) { innerPadding ->
        if (!state.isLoading) {
            AppAdaptiveTwoPaneLayout(
                startPane = {
                    SelectedIcon(
                        icon = state.form.icon,
                        hasDashedBorder = !state.isEditMode,
                        onClick = { onAction(HabitEditorAction.OnIconPickerToggle) }
                    )
                    if (state.isIconPickerOpen) {
                        IconPicker(
                            selectedIcon = state.form.icon,
                            onIconSelect = { onAction(HabitEditorAction.OnIconSelect(it)) },
                            modifier = Modifier.padding(top = 24.dp)
                        )
                    }
                },
                endPane = {
                    NameField(
                        name = state.form.name,
                        hasError = state.hasNameError,
                        onAction = onAction
                    )
                    DayPicker(
                        selectedDays = state.form.days,
                        onDayToggle = { onAction(HabitEditorAction.OnDayToggle(it)) },
                        modifier = Modifier.padding(top = 18.dp, bottom = 28.dp),
                        error = if (state.hasDaysError) stringResource(R.string.days_error) else null
                    )
                    AppButton(
                        text = stringResource(
                            if (state.isEditMode) R.string.save_changes else R.string.save_habit
                        ),
                        onClick = { onAction(HabitEditorAction.OnSaveClick) },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = state.canSave
                    )
                    AppTextButton(
                        text = stringResource(
                            if (state.isEditMode) R.string.delete_habit else R.string.discard_habit
                        ),
                        onClick = {
                            if (state.isEditMode) {
                                onAction(HabitEditorAction.OnDeleteClick)
                            } else {
                                onNavigateBack()
                            }
                        },
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .padding(top = 4.dp),
                        enabled = !state.isSubmitting,
                        color = MaterialTheme.colorScheme.error
                    )
                },
                contentPadding = innerPadding and PaddingValues(20.dp)
            )
        }
    }

    HabitEditorDialogs(
        dialog = state.dialog,
        onAction = onAction,
        onNavigateBack = onNavigateBack
    )
}

@Composable
private fun NameField(
    name: String,
    hasError: Boolean,
    onAction: (HabitEditorAction) -> Unit,
    modifier: Modifier = Modifier
) {
    AppTextField(
        value = name,
        onValueChange = { onAction(HabitEditorAction.OnNameChange(it)) },
        label = stringResource(R.string.name_label),
        modifier = modifier,
        placeholder = stringResource(R.string.name_placeholder),
        error = if (hasError) stringResource(R.string.name_error) else null,
        counter = stringResource(R.string.progress_fraction, name.length, MAX_NAME_LENGTH),
        keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.Sentences,
            imeAction = ImeAction.Done
        ),
        onFocusLost = { onAction(HabitEditorAction.OnNameFocusLost) }
    )
}

@Composable
private fun HabitEditorDialogs(
    dialog: HabitEditorDialog?,
    onAction: (HabitEditorAction) -> Unit,
    onNavigateBack: () -> Unit
) {
    when (dialog) {
        HabitEditorDialog.DISCARD_CHANGES -> AppConfirmationDialog(
            title = stringResource(R.string.discard_changes_title),
            text = stringResource(R.string.discard_changes_text),
            confirmText = stringResource(R.string.discard),
            dismissText = stringResource(R.string.keep_editing),
            onConfirm = {
                onAction(HabitEditorAction.OnDialogDismiss)
                onNavigateBack()
            },
            onDismiss = { onAction(HabitEditorAction.OnDialogDismiss) }
        )
        HabitEditorDialog.DELETE_HABIT -> AppConfirmationDialog(
            title = stringResource(R.string.delete_habit_title),
            text = stringResource(R.string.delete_habit_text),
            confirmText = stringResource(R.string.delete),
            dismissText = stringResource(R.string.cancel),
            onConfirm = { onAction(HabitEditorAction.OnDeleteConfirm) },
            onDismiss = { onAction(HabitEditorAction.OnDialogDismiss) }
        )
        null -> Unit
    }
}

@Preview(name = "Create", device = "spec:width=375dp,height=900dp")
@Preview(name = "Create, landscape", device = "spec:width=800dp,height=375dp")
@Composable
private fun HabitEditorScreenCreatePreview() {
    HabitTrackerTheme {
        HabitEditorScreen(
            state = HabitEditorState(form = HabitForm(name = "Morning Run")),
            onAction = {},
            onNavigateBack = {}
        )
    }
}

@Preview(name = "Edit", device = "spec:width=375dp,height=700dp")
@Composable
private fun HabitEditorScreenEditPreview() {
    HabitTrackerTheme {
        HabitEditorScreen(
            state = HabitEditorState(
                isEditMode = true,
                form = HabitForm(name = "Drink Water", icon = HabitIcon.WATER),
                isIconPickerOpen = false
            ),
            onAction = {},
            onNavigateBack = {}
        )
    }
}

@Preview(name = "Errors", device = "spec:width=375dp,height=700dp")
@Composable
private fun HabitEditorScreenErrorsPreview() {
    HabitTrackerTheme {
        HabitEditorScreen(
            state = HabitEditorState(
                form = HabitForm(days = emptySet()),
                isNameTouched = true,
                isIconPickerOpen = false
            ),
            onAction = {},
            onNavigateBack = {}
        )
    }
}
