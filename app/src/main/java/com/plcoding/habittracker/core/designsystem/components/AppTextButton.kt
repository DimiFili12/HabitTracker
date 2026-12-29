package com.plcoding.habittracker.core.designsystem.components

import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.theme.textTertiary

@Composable
fun AppTextButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    color: Color = MaterialTheme.colorScheme.primary
) {
    TextButton(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        colors = ButtonDefaults.textButtonColors(
            contentColor = color,
            disabledContentColor = MaterialTheme.colorScheme.textTertiary
        )
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium
        )
    }
}

@Preview(name = "Default")
@Composable
private fun AppTextButtonPreview() {
    HabitTrackerTheme {
        AppTextButton(text = "Keep editing", onClick = {})
    }
}

@Preview(name = "Destructive")
@Composable
private fun AppTextButtonDestructivePreview() {
    HabitTrackerTheme {
        AppTextButton(
            text = "Delete Habit",
            onClick = {},
            color = MaterialTheme.colorScheme.error
        )
    }
}

@Preview(name = "Disabled")
@Composable
private fun AppTextButtonDisabledPreview() {
    HabitTrackerTheme {
        AppTextButton(text = "Delete Habit", onClick = {}, enabled = false)
    }
}
