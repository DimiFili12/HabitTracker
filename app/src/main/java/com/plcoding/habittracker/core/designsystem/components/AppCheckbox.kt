package com.plcoding.habittracker.core.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconToggleButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.plcoding.habittracker.core.designsystem.icons.AppIcons
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.theme.success

/** Circular checkbox. The circle is 30dp, but its touch target is 48dp. */
@Composable
fun AppCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    OutlinedIconToggleButton(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier
            .minimumInteractiveComponentSize()
            .size(30.dp)
            .semantics { this.contentDescription = contentDescription },
        shape = CircleShape,
        colors = IconButtonDefaults.outlinedIconToggleButtonColors(
            containerColor = Color.Transparent,
            checkedContainerColor = colors.success,
            checkedContentColor = colors.background
        ),
        border = if (checked) null else BorderStroke(2.dp, colors.outline)
    ) {
        if (checked) {
            Icon(
                painter = AppIcons.Check,
                contentDescription = null,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}

@Preview(name = "Checked")
@Composable
private fun AppCheckboxCheckedPreview() {
    HabitTrackerTheme {
        AppCheckbox(checked = true, onCheckedChange = {}, contentDescription = "Done")
    }
}

@Preview(name = "Unchecked")
@Composable
private fun AppCheckboxUncheckedPreview() {
    HabitTrackerTheme {
        AppCheckbox(checked = false, onCheckedChange = {}, contentDescription = "Done")
    }
}
