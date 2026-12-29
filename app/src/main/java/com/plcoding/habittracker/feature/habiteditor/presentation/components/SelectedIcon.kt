package com.plcoding.habittracker.feature.habiteditor.presentation.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.plcoding.habittracker.R
import com.plcoding.habittracker.core.designsystem.components.AppIconTile
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.theme.labelDetail
import com.plcoding.habittracker.core.designsystem.util.dashedBorder
import com.plcoding.habittracker.core.domain.habit.HabitIcon
import com.plcoding.habittracker.core.presentation.habit.drawableRes
import com.plcoding.habittracker.core.presentation.habit.nameRes

@Composable
internal fun SelectedIcon(
    icon: HabitIcon,
    hasDashedBorder: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val primary = MaterialTheme.colorScheme.primary
    val iconName = stringResource(icon.nameRes)
    val cornerRadius = 20.dp
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .clickable(role = Role.Button, onClick = onClick)
            .padding(end = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AppIconTile(
            icon = painterResource(icon.drawableRes),
            modifier = Modifier
                .semantics { contentDescription = iconName }
                .then(
                    if (hasDashedBorder) {
                        Modifier.dashedBorder(2.dp, primary, cornerRadius, dashLength = 6.dp)
                    } else {
                        Modifier.border(2.dp, primary, RoundedCornerShape(cornerRadius))
                    }
                ),
            size = 72.dp,
            iconSize = 28.dp,
            cornerRadius = cornerRadius,
            containerColor = MaterialTheme.colorScheme.surface,
            tint = primary
        )
        Text(
            text = stringResource(R.string.change_icon),
            color = primary,
            style = MaterialTheme.typography.labelDetail
        )
    }
}

@Preview(name = "Create mode")
@Composable
private fun SelectedIconDashedPreview() {
    HabitTrackerTheme {
        SelectedIcon(icon = HabitIcon.RUN, hasDashedBorder = true, onClick = {})
    }
}

@Preview(name = "Edit mode")
@Composable
private fun SelectedIconSolidPreview() {
    HabitTrackerTheme {
        SelectedIcon(icon = HabitIcon.WATER, hasDashedBorder = false, onClick = {})
    }
}
