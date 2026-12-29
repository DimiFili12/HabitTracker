package com.plcoding.habittracker.feature.stats.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.plcoding.habittracker.R
import com.plcoding.habittracker.core.designsystem.components.AppCard
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.theme.labelChart
import com.plcoding.habittracker.core.designsystem.theme.textTertiary
import com.plcoding.habittracker.core.designsystem.util.dashedBorder
import com.plcoding.habittracker.feature.stats.presentation.HeatmapDayStatus
import com.plcoding.habittracker.feature.stats.presentation.HeatmapDayUi
import java.time.DayOfWeek
import java.time.format.TextStyle
import java.util.Locale

private val WeekLabelWidth = 28.dp
private val CellGap = 4.dp
private val CellCornerRadius = 6.dp

/** Results in cells of 32dp. They only get smaller if there isn't enough space. */
private val GridMaxWidth = WeekLabelWidth + (32.dp + CellGap) * 7

private val LegendRatios = listOf(0f, 0.25f, 0.5f, 0.75f, 1f)

@Composable
internal fun ActivityHeatmap(
    weeks: List<List<HeatmapDayUi>>,
    modifier: Modifier = Modifier
) {
    AppCard(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.widthIn(max = GridMaxWidth),
                verticalArrangement = Arrangement.spacedBy(CellGap)
            ) {
                DayLabels(modifier = Modifier.padding(bottom = 2.dp))
                weeks.forEachIndexed { index, days ->
                    WeekRow(
                        label = stringResource(R.string.week_label, index + 1),
                        days = days
                    )
                }
            }
            Legend(
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(top = 10.dp)
            )
        }
    }
}

@Composable
private fun DayLabels(modifier: Modifier = Modifier) {
    Row(
        // Every cell already announces its full date.
        modifier = modifier
            .padding(start = WeekLabelWidth + CellGap)
            .clearAndSetSemantics {},
        horizontalArrangement = Arrangement.spacedBy(CellGap)
    ) {
        DayOfWeek.entries.forEach { day ->
            ChartLabel(
                text = day.getDisplayName(TextStyle.NARROW, Locale.ENGLISH),
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun WeekRow(
    label: String,
    days: List<HeatmapDayUi>,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(CellGap),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ChartLabel(
            text = label,
            modifier = Modifier
                .width(WeekLabelWidth)
                .padding(end = 4.dp),
            textAlign = TextAlign.End
        )
        days.forEach { day ->
            DayCell(day = day)
        }
    }
}

@Composable
private fun RowScope.DayCell(day: HeatmapDayUi) {
    val colors = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(CellCornerRadius)
    val description = when (day.status) {
        HeatmapDayStatus.Future -> stringResource(R.string.cd_day_future, day.formattedDate)
        HeatmapDayStatus.Unscheduled ->
            stringResource(R.string.cd_day_unscheduled, day.formattedDate)
        is HeatmapDayStatus.Scheduled -> stringResource(
            R.string.cd_day_progress,
            day.formattedDate,
            day.status.percent
        )
    }
    val statusModifier = when (day.status) {
        HeatmapDayStatus.Future -> Modifier.dashedBorder(
            width = 1.dp,
            color = colors.outline,
            cornerRadius = CellCornerRadius
        )
        HeatmapDayStatus.Unscheduled ->
            if (day.isToday) Modifier else Modifier.border(1.dp, colors.outline, shape)
        is HeatmapDayStatus.Scheduled ->
            Modifier.background(colors.heatmapColor(day.status.ratio), shape)
    }
    Box(
        modifier = Modifier
            .weight(1f)
            .aspectRatio(1f)
            .then(statusModifier)
            .then(if (day.isToday) Modifier.border(2.dp, colors.secondary, shape) else Modifier)
            .semantics { contentDescription = description }
    )
}

@Composable
private fun Legend(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.clearAndSetSemantics {},
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ChartLabel(text = stringResource(R.string.legend_less))
        LegendRatios.forEach { ratio ->
            Box(
                modifier = Modifier
                    .size(14.dp)
                    .background(
                        color = MaterialTheme.colorScheme.heatmapColor(ratio),
                        shape = RoundedCornerShape(3.dp)
                    )
            )
        }
        ChartLabel(text = stringResource(R.string.legend_more))
    }
}

@Composable
private fun ChartLabel(
    text: String,
    modifier: Modifier = Modifier,
    textAlign: TextAlign? = null
) {
    Text(
        text = text,
        modifier = modifier,
        color = MaterialTheme.colorScheme.textTertiary,
        textAlign = textAlign,
        maxLines = 1,
        style = MaterialTheme.typography.labelChart
    )
}

/** Interpolates between the colors of [LegendRatios]. */
private fun ColorScheme.heatmapColor(ratio: Float): Color {
    val stops = listOf(
        surfaceVariant,
        primary.copy(alpha = 0.3f),
        primary.copy(alpha = 0.6f),
        primary.copy(alpha = 0.85f),
        primary
    )
    val position = ratio.coerceIn(0f, 1f) * (stops.size - 1)
    val index = position.toInt().coerceAtMost(stops.size - 2)
    return lerp(stops[index], stops[index + 1], position - index)
}

@Preview(name = "All day types", widthDp = 335)
@Preview(name = "Narrow", widthDp = 260)
@Composable
private fun ActivityHeatmapPreview() {
    HabitTrackerTheme {
        ActivityHeatmap(weeks = previewHeatmapWeeks)
    }
}

internal val previewHeatmapWeeks = List(28) { index ->
    HeatmapDayUi(
        formattedDate = "April ${index + 1}",
        isToday = index == 25,
        status = when {
            index > 25 -> HeatmapDayStatus.Future
            index < 4 -> HeatmapDayStatus.Unscheduled
            else -> HeatmapDayStatus.Scheduled(
                ratio = (index * 3 % 8) / 7f,
                percent = (index * 3 % 8) * 100 / 7
            )
        }
    )
}.chunked(7)
