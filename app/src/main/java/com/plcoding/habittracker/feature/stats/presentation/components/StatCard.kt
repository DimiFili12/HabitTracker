package com.plcoding.habittracker.feature.stats.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.plcoding.habittracker.core.designsystem.components.AppCard
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.theme.labelStat
import com.plcoding.habittracker.core.designsystem.theme.textTertiary

@Composable
internal fun StatCard(
    label: String,
    value: String,
    valueColor: Color,
    modifier: Modifier = Modifier
) {
    AppCard(modifier = modifier) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = label,
                color = MaterialTheme.colorScheme.textTertiary,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
                style = MaterialTheme.typography.labelStat
            )
            Text(
                text = value,
                color = valueColor,
                autoSize = TextAutoSize.StepBased(
                    minFontSize = 12.sp,
                    maxFontSize = MaterialTheme.typography.headlineMedium.fontSize
                ),
                maxLines = 1,
                style = MaterialTheme.typography.headlineMedium
            )
        }
    }
}

@Preview(name = "Default", widthDp = 105)
@Preview(name = "Narrow", widthDp = 80)
@Composable
private fun StatCardPreview() {
    HabitTrackerTheme {
        StatCard(
            label = "This Week",
            value = "100%",
            valueColor = MaterialTheme.colorScheme.secondary
        )
    }
}
