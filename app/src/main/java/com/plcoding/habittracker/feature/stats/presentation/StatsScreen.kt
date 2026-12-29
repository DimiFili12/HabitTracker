package com.plcoding.habittracker.feature.stats.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.plcoding.habittracker.R
import com.plcoding.habittracker.core.designsystem.components.AppScaffold
import com.plcoding.habittracker.core.designsystem.components.AppTopBar
import com.plcoding.habittracker.core.designsystem.components.layouts.AppAdaptiveTwoPaneLayout
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.theme.success
import com.plcoding.habittracker.core.designsystem.util.and
import com.plcoding.habittracker.core.domain.habit.HabitIcon
import com.plcoding.habittracker.feature.stats.presentation.components.ActivityHeatmap
import com.plcoding.habittracker.feature.stats.presentation.components.HabitStreakItem
import com.plcoding.habittracker.feature.stats.presentation.components.StatCard
import com.plcoding.habittracker.feature.stats.presentation.components.previewHeatmapWeeks
import org.koin.androidx.compose.koinViewModel

@Composable
fun StatsRoot(
    onBackClick: () -> Unit,
    onHabitClick: (Long) -> Unit,
    viewModel: StatsViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    StatsScreen(
        state = state,
        onBackClick = onBackClick,
        onHabitClick = onHabitClick
    )
}

@Composable
fun StatsScreen(
    state: StatsState,
    onBackClick: () -> Unit,
    onHabitClick: (Long) -> Unit
) {
    AppScaffold(
        topBar = {
            AppTopBar(title = stringResource(R.string.stats_title), onBackClick = onBackClick)
        }
    ) { innerPadding ->
        if (!state.isLoading) {
            AppAdaptiveTwoPaneLayout(
                startPane = {
                    SummaryCards(
                        weekPercent = state.weekPercent,
                        bestStreak = state.bestStreak,
                        activeCount = state.activeCount
                    )
                    SectionTitle(
                        text = stringResource(R.string.activity_title),
                        modifier = Modifier.padding(top = 24.dp, bottom = 10.dp)
                    )
                    ActivityHeatmap(weeks = state.heatmapWeeks)
                },
                endPane = {
                    if (state.streaks.isNotEmpty()) {
                        StreakList(streaks = state.streaks, onHabitClick = onHabitClick)
                    }
                },
                contentPadding = innerPadding and PaddingValues(
                    start = 20.dp,
                    top = 12.dp,
                    end = 20.dp,
                    bottom = 24.dp
                ),
                spacing = 20.dp
            )
        }
    }
}

@Composable
private fun SummaryCards(
    weekPercent: Int,
    bestStreak: Int,
    activeCount: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        StatCard(
            label = stringResource(R.string.stats_this_week),
            value = stringResource(R.string.percent, weekPercent),
            valueColor = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.weight(1f)
        )
        StatCard(
            label = stringResource(R.string.stats_best_streak),
            value = bestStreak.toString(),
            valueColor = MaterialTheme.colorScheme.success,
            modifier = Modifier.weight(1f)
        )
        StatCard(
            label = stringResource(R.string.stats_active),
            value = activeCount.toString(),
            valueColor = MaterialTheme.colorScheme.tertiary,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun StreakList(
    streaks: List<HabitStreakUi>,
    onHabitClick: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        SectionTitle(
            text = stringResource(R.string.streaks_title),
            modifier = Modifier.padding(bottom = 2.dp)
        )
        streaks.forEach { streak ->
            HabitStreakItem(
                streak = streak,
                onClick = { onHabitClick(streak.id) }
            )
        }
    }
}

@Composable
private fun SectionTitle(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = text,
        modifier = modifier.semantics { heading() },
        style = MaterialTheme.typography.titleSmall
    )
}

@Preview(name = "Habits", device = "spec:width=375dp,height=800dp")
@Preview(name = "Habits, landscape", device = "spec:width=800dp,height=375dp")
@Composable
private fun StatsScreenPreview() {
    HabitTrackerTheme {
        StatsScreen(
            state = StatsState(
                isLoading = false,
                weekPercent = 87,
                bestStreak = 21,
                activeCount = 3,
                heatmapWeeks = previewHeatmapWeeks,
                streaks = listOf(
                    HabitStreakUi(1, "Morning Run", HabitIcon.RUN, 12, 18),
                    HabitStreakUi(2, "Read 30min", HabitIcon.READ, 5, 21),
                    HabitStreakUi(3, "Drink Water", HabitIcon.WATER, 3, 9)
                )
            ),
            onBackClick = {},
            onHabitClick = {}
        )
    }
}

@Preview(name = "No habits", device = "spec:width=375dp,height=800dp")
@Composable
private fun StatsScreenEmptyPreview() {
    HabitTrackerTheme {
        StatsScreen(
            state = StatsState(
                isLoading = false,
                heatmapWeeks = previewHeatmapWeeks.map { week ->
                    week.map { it.copy(status = HeatmapDayStatus.Unscheduled) }
                }
            ),
            onBackClick = {},
            onHabitClick = {}
        )
    }
}
