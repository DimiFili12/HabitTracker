package com.plcoding.habittracker.feature.today.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.plcoding.habittracker.R
import com.plcoding.habittracker.core.designsystem.components.AppCard
import com.plcoding.habittracker.core.designsystem.components.AppCheckbox
import com.plcoding.habittracker.core.designsystem.components.AppIconTile
import com.plcoding.habittracker.core.designsystem.icons.AppIcons
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.theme.labelDetail
import com.plcoding.habittracker.core.designsystem.theme.streak
import com.plcoding.habittracker.core.designsystem.theme.textTertiary
import com.plcoding.habittracker.core.domain.habit.HabitIcon
import com.plcoding.habittracker.core.presentation.habit.drawableRes
import com.plcoding.habittracker.feature.today.presentation.TodayHabitUi

@Composable
internal fun HabitCard(
    habit: TodayHabitUi,
    onClick: () -> Unit,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    AppCard(modifier = modifier, onClick = onClick) {
        Row(
            // The checkbox brings 9dp of invisible touch padding on the right.
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 14.dp, top = 11.dp, end = 5.dp, bottom = 11.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppIconTile(icon = painterResource(habit.icon.drawableRes))
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp, end = 3.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = habit.name,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 2,
                    style = MaterialTheme.typography.titleSmall
                )
                StreakInfo(streak = habit.streak)
            }
            AppCheckbox(
                checked = habit.isCompleted,
                onCheckedChange = onCheckedChange,
                contentDescription = stringResource(R.string.cd_habit_done, habit.name)
            )
        }
    }
}

@Composable
private fun StreakInfo(
    streak: Int,
    modifier: Modifier = Modifier
) {
    val style = MaterialTheme.typography.labelDetail
    if (streak == 0) {
        Text(
            text = stringResource(R.string.no_streak),
            modifier = modifier,
            color = MaterialTheme.colorScheme.textTertiary,
            style = style
        )
    } else {
        Row(
            modifier = modifier,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = AppIcons.Star,
                contentDescription = null,
                modifier = Modifier.size(11.dp),
                tint = MaterialTheme.colorScheme.streak
            )
            Text(
                text = stringResource(R.string.day_streak, streak),
                color = MaterialTheme.colorScheme.streak,
                style = style
            )
        }
    }
}

@Preview(name = "Completed")
@Composable
private fun HabitCardCompletedPreview() {
    HabitTrackerTheme {
        HabitCard(
            habit = TodayHabitUi(1, "Morning Run", HabitIcon.RUN, 12, true),
            onClick = {},
            onCheckedChange = {}
        )
    }
}

@Preview(name = "Open, no streak")
@Composable
private fun HabitCardNoStreakPreview() {
    HabitTrackerTheme {
        HabitCard(
            habit = TodayHabitUi(1, "Meditate", HabitIcon.MEDITATE, 0, false),
            onClick = {},
            onCheckedChange = {}
        )
    }
}

@Preview(name = "Long name", widthDp = 320)
@Preview(name = "Long name, large font", widthDp = 320, fontScale = 2f)
@Composable
private fun HabitCardLongNamePreview() {
    HabitTrackerTheme {
        HabitCard(
            habit = TodayHabitUi(
                id = 1,
                name = "Write down three things that I am grateful for now",
                icon = HabitIcon.GRATITUDE,
                streak = 3,
                isCompleted = false
            ),
            onClick = {},
            onCheckedChange = {}
        )
    }
}
