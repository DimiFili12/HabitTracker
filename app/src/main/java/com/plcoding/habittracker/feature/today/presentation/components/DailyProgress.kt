package com.plcoding.habittracker.feature.today.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.plcoding.habittracker.R
import com.plcoding.habittracker.core.designsystem.components.AppProgressBar
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.theme.textTertiary

@Composable
internal fun DailyProgress(
    completedCount: Int,
    totalCount: Int,
    progress: Float,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Row {
            Text(
                text = stringResource(R.string.daily_progress),
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.textTertiary,
                style = MaterialTheme.typography.labelMedium
            )
            Text(
                text = stringResource(R.string.progress_fraction, completedCount, totalCount),
                color = MaterialTheme.colorScheme.secondary,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        AppProgressBar(
            progress = { progress },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview
@Composable
private fun DailyProgressPreview() {
    HabitTrackerTheme {
        DailyProgress(completedCount = 5, totalCount = 7, progress = 5 / 7f)
    }
}
