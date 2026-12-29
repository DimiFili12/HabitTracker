package com.plcoding.habittracker.core.designsystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.theme.labelDetail
import com.plcoding.habittracker.core.designsystem.theme.textTertiary

/**
 * Single-line text field with a caption above it.
 *
 * @param counter Shown at the end below the field, e.g. "12 / 50".
 * @param onFocusLost Called when the user leaves the field after having focused it.
 */
@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    error: String? = null,
    counter: String? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    onFocusLost: () -> Unit = {}
) {
    var isFocused by remember { mutableStateOf(false) }
    val colors = MaterialTheme.colorScheme
    val textStyle = MaterialTheme.typography.bodyMedium.copy(fontSize = 15.sp)

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        AppSectionLabel(text = label)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = label }
                .onFocusChanged {
                    if (isFocused && !it.isFocused) onFocusLost()
                    isFocused = it.isFocused
                },
            textStyle = textStyle,
            placeholder = placeholder?.let { { Text(text = it, style = textStyle) } },
            supportingText = if (error != null || counter != null) {
                { SupportingText(error = error, counter = counter) }
            } else null,
            isError = error != null,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = colors.surface,
                unfocusedContainerColor = colors.surface,
                errorContainerColor = colors.surface,
                unfocusedPlaceholderColor = colors.textTertiary,
                focusedPlaceholderColor = colors.textTertiary,
                errorPlaceholderColor = colors.textTertiary
            )
        )
    }
}

@Composable
private fun SupportingText(
    error: String?,
    counter: String?
) {
    val style = MaterialTheme.typography.labelDetail
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = error.orEmpty(),
            modifier = Modifier.weight(1f),
            color = MaterialTheme.colorScheme.error,
            style = style
        )
        if (counter != null) {
            Text(
                text = counter,
                color = MaterialTheme.colorScheme.textTertiary,
                style = style
            )
        }
    }
}

@Preview(name = "Filled")
@Composable
private fun AppTextFieldPreview() {
    HabitTrackerTheme {
        AppTextField(
            value = "Morning Run",
            onValueChange = {},
            label = "Name",
            counter = "11 / 50"
        )
    }
}

@Preview(name = "Placeholder")
@Composable
private fun AppTextFieldPlaceholderPreview() {
    HabitTrackerTheme {
        AppTextField(
            value = "",
            onValueChange = {},
            label = "Name",
            placeholder = "e.g. Morning Run"
        )
    }
}

@Preview(name = "Error")
@Composable
private fun AppTextFieldErrorPreview() {
    HabitTrackerTheme {
        AppTextField(
            value = "",
            onValueChange = {},
            label = "Name",
            error = "Enter a name",
            counter = "0 / 50"
        )
    }
}
