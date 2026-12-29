package com.plcoding.habittracker.feature.habiteditor.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.plcoding.habittracker.R
import com.plcoding.habittracker.core.designsystem.components.AppCard
import com.plcoding.habittracker.core.designsystem.components.AppSectionLabel
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.theme.primaryLight
import com.plcoding.habittracker.core.domain.habit.HabitIcon
import com.plcoding.habittracker.core.presentation.habit.drawableRes
import com.plcoding.habittracker.core.presentation.habit.nameRes

private const val COLUMN_COUNT = 5

@Composable
internal fun IconPicker(
    selectedIcon: HabitIcon,
    onIconSelect: (HabitIcon) -> Unit,
    modifier: Modifier = Modifier
) {
    AppCard(modifier = modifier.widthIn(max = 400.dp)) {
        Column(
            modifier = Modifier
                .padding(14.dp)
                .selectableGroup(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AppSectionLabel(
                text = stringResource(R.string.choose_icon),
                modifier = Modifier.padding(bottom = 2.dp)
            )
            HabitIcon.entries.chunked(COLUMN_COUNT).forEach { icons ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    icons.forEach { icon ->
                        IconOption(
                            icon = icon,
                            isSelected = icon == selectedIcon,
                            onClick = { onIconSelect(icon) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun IconOption(
    icon: HabitIcon,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    Surface(
        selected = isSelected,
        onClick = onClick,
        modifier = modifier
            .aspectRatio(1f)
            .semantics { role = Role.RadioButton },
        shape = RoundedCornerShape(12.dp),
        color = if (isSelected) colors.primary else colors.surfaceVariant,
        contentColor = if (isSelected) colors.onPrimary else colors.secondary,
        border = if (isSelected) BorderStroke(2.dp, colors.primaryLight) else null
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                painter = painterResource(icon.drawableRes),
                contentDescription = stringResource(icon.nameRes),
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

@Preview(widthDp = 335)
@Composable
private fun IconPickerPreview() {
    HabitTrackerTheme {
        IconPicker(
            selectedIcon = HabitIcon.RUN,
            onIconSelect = {},
            modifier = Modifier.fillMaxWidth()
        )
    }
}
