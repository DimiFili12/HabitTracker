package com.plcoding.habittracker.feature.habiteditor.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.plcoding.habittracker.R
import com.plcoding.habittracker.core.designsystem.components.AppSectionLabel
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.theme.labelDetail
import com.plcoding.habittracker.core.designsystem.theme.textTertiary
import java.time.DayOfWeek
import java.time.format.TextStyle
import java.util.Locale

@Composable
internal fun DayPicker(
    selectedDays: Set<DayOfWeek>,
    onDayToggle: (DayOfWeek) -> Unit,
    modifier: Modifier = Modifier,
    error: String? = null
) {
    Column(modifier = modifier) {
        AppSectionLabel(text = stringResource(R.string.repeat_on_label))
        Row(
            modifier = Modifier.padding(top = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            DayOfWeek.entries.forEach { day ->
                DayButton(
                    day = day,
                    isSelected = day in selectedDays,
                    onToggle = { onDayToggle(day) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
        if (error != null) {
            Text(
                text = error,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.labelDetail
            )
        }
    }
}

@Composable
private fun DayButton(
    day: DayOfWeek,
    isSelected: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    val fullName = day.getDisplayName(TextStyle.FULL, Locale.ENGLISH)
    Surface(
        checked = isSelected,
        onCheckedChange = { onToggle() },
        modifier = modifier.semantics {
            role = Role.Checkbox
            contentDescription = fullName
        },
        shape = RoundedCornerShape(10.dp),
        color = if (isSelected) colors.surfaceBright else colors.surface,
        contentColor = if (isSelected) colors.secondary else colors.textTertiary,
        border = if (isSelected) {
            BorderStroke(1.5.dp, colors.primary)
        } else {
            BorderStroke(1.dp, colors.outline)
        }
    ) {
        Box(
            modifier = Modifier.padding(vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = day.getDisplayName(TextStyle.NARROW, Locale.ENGLISH),
                modifier = Modifier.clearAndSetSemantics {},
                maxLines = 1,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Preview(name = "Weekdays", widthDp = 335)
@Composable
private fun DayPickerPreview() {
    HabitTrackerTheme {
        DayPicker(
            selectedDays = DayOfWeek.entries.take(5).toSet(),
            onDayToggle = {}
        )
    }
}

@Preview(name = "Error", widthDp = 335)
@Composable
private fun DayPickerErrorPreview() {
    HabitTrackerTheme {
        DayPicker(
            selectedDays = emptySet(),
            onDayToggle = {},
            error = "Select at least one day"
        )
    }
}
