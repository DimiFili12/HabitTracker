package com.plcoding.habittracker.feature.stats.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.plcoding.habittracker.R
import com.plcoding.habittracker.core.designsystem.components.AppCard
import com.plcoding.habittracker.core.designsystem.components.AppIconTile
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.theme.labelStat
import com.plcoding.habittracker.core.designsystem.theme.success
import com.plcoding.habittracker.core.designsystem.theme.textTertiary
import com.plcoding.habittracker.core.domain.habit.HabitIcon
import com.plcoding.habittracker.core.presentation.habit.drawableRes
import com.plcoding.habittracker.feature.stats.presentation.HabitStreakUi

@Composable
internal fun HabitStreakItem(
    streak: HabitStreakUi,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    AppCard(
        modifier = modifier,
        onClick = onClick,
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppIconTile(
                icon = painterResource(streak.icon.drawableRes),
                size = 36.dp,
                iconSize = 18.dp,
                cornerRadius = 10.dp
            )
            Text(
                text = streak.name,
                modifier = Modifier.weight(1f),
                overflow = TextOverflow.Ellipsis,
                maxLines = 2,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold
            )
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = streak.currentStreak.toString(),
                    color = MaterialTheme.colorScheme.success,
                    style = MaterialTheme.typography.labelLarge
                )
                Text(
                    text = stringResource(R.string.best_streak, streak.bestStreak),
                    color = MaterialTheme.colorScheme.textTertiary,
                    style = MaterialTheme.typography.labelStat
                )
            }
        }
    }
}

@Preview(name = "Default")
@Composable
private fun HabitStreakItemPreview() {
    HabitTrackerTheme {
        HabitStreakItem(
            streak = HabitStreakUi(1, "Morning Run", HabitIcon.RUN, 12, 18),
            onClick = {}
        )
    }
}

@Preview(name = "Long name", widthDp = 280)
@Composable
private fun HabitStreakItemLongNamePreview() {
    HabitTrackerTheme {
        HabitStreakItem(
            streak = HabitStreakUi(
                id = 1,
                name = "Write down three things that I am grateful for now",
                icon = HabitIcon.GRATITUDE,
                currentStreak = 0,
                bestStreak = 121
            ),
            onClick = {}
        )
    }
}
