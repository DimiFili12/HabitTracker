package com.plcoding.habittracker.feature.today.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.plcoding.habittracker.R
import com.plcoding.habittracker.core.designsystem.components.AppEmptyState
import com.plcoding.habittracker.core.designsystem.components.AppFloatingActionButton
import com.plcoding.habittracker.core.designsystem.components.AppIconButton
import com.plcoding.habittracker.core.designsystem.components.AppScaffold
import com.plcoding.habittracker.core.designsystem.components.AppTopBar
import com.plcoding.habittracker.core.designsystem.icons.AppIcons
import com.plcoding.habittracker.core.designsystem.theme.HabitTrackerTheme
import com.plcoding.habittracker.core.designsystem.util.and
import com.plcoding.habittracker.core.designsystem.util.isWideWindow
import com.plcoding.habittracker.core.domain.habit.HabitIcon
import com.plcoding.habittracker.core.presentation.util.ObserveAsEvents
import com.plcoding.habittracker.feature.today.presentation.components.DailyProgress
import com.plcoding.habittracker.feature.today.presentation.components.HabitCard
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@Composable
fun TodayRoot(
    onStatsClick: () -> Unit,
    onAddHabitClick: () -> Unit,
    onHabitClick: (Long) -> Unit,
    viewModel: TodayViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            is TodayEvent.ShowSnackbar -> scope.launch {
                snackbarHostState.showSnackbar(event.message.asString(context))
            }
        }
    }

    TodayScreen(
        state = state,
        onAction = viewModel::onAction,
        onStatsClick = onStatsClick,
        onAddHabitClick = onAddHabitClick,
        onHabitClick = onHabitClick,
        snackbarHostState = snackbarHostState
    )
}

@Composable
fun TodayScreen(
    state: TodayState,
    onAction: (TodayAction) -> Unit,
    onStatsClick: () -> Unit,
    onAddHabitClick: () -> Unit,
    onHabitClick: (Long) -> Unit,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() }
) {
    AppScaffold(
        topBar = {
            TodayHeader(state = state, onStatsClick = onStatsClick)
        },
        snackbarHostState = snackbarHostState,
        floatingActionButton = {
            AppFloatingActionButton(
                icon = AppIcons.Add,
                contentDescription = stringResource(R.string.cd_add_habit),
                onClick = onAddHabitClick,
                modifier = Modifier.padding(end = 4.dp, bottom = 4.dp)
            )
        }
    ) { innerPadding ->
        when (val content = state.content) {
            TodayContent.Loading -> Unit
            TodayContent.NoHabits -> AppEmptyState(
                title = stringResource(R.string.no_habits_title),
                description = stringResource(R.string.no_habits_description),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
            TodayContent.RestDay -> AppEmptyState(
                title = stringResource(R.string.rest_day_title),
                description = stringResource(R.string.rest_day_description),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
            is TodayContent.Habits -> LazyVerticalGrid(
                columns = GridCells.Fixed(if (isWideWindow()) 2 else 1),
                modifier = Modifier.fillMaxSize(),
                contentPadding = innerPadding and PaddingValues(
                    start = 20.dp,
                    top = 8.dp,
                    end = 20.dp,
                    bottom = 100.dp
                ),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(items = content.habits, key = { it.id }) { habit ->
                    HabitCard(
                        habit = habit,
                        onClick = { onHabitClick(habit.id) },
                        onCheckedChange = { isCompleted ->
                            onAction(TodayAction.OnHabitCheckedChange(habit.id, isCompleted))
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun TodayHeader(
    state: TodayState,
    onStatsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        AppTopBar(
            title = stringResource(R.string.today_title),
            overline = state.formattedDate,
            titleStyle = MaterialTheme.typography.headlineMedium,
            actions = {
                AppIconButton(
                    icon = AppIcons.Stats,
                    contentDescription = stringResource(R.string.cd_open_stats),
                    onClick = onStatsClick,
                    tint = MaterialTheme.colorScheme.secondary,
                    containerSize = 44.dp,
                    iconSize = 22.dp
                )
            }
        )
        if (state.content is TodayContent.Habits) {
            DailyProgress(
                completedCount = state.content.completedCount,
                totalCount = state.content.habits.size,
                progress = state.content.progress,
                modifier = Modifier
                    .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal))
                    .padding(start = 20.dp, top = 4.dp, end = 20.dp, bottom = 8.dp)
            )
        }
    }
}

@Composable
private fun TodayScreenPreview(content: TodayContent) {
    HabitTrackerTheme {
        TodayScreen(
            state = TodayState(formattedDate = "Monday, April 6", content = content),
            onAction = {},
            onStatsClick = {},
            onAddHabitClick = {},
            onHabitClick = {}
        )
    }
}

@Preview(name = "Habits", device = "spec:width=375dp,height=700dp")
@Preview(name = "Habits, landscape", device = "spec:width=800dp,height=375dp")
@Composable
private fun TodayScreenHabitsPreview() {
    TodayScreenPreview(
        content = TodayContent.Habits(
            habits = listOf(
                TodayHabitUi(1, "Morning Run", HabitIcon.RUN, 12, true),
                TodayHabitUi(2, "Read 30min", HabitIcon.READ, 5, true),
                TodayHabitUi(3, "Drink Water", HabitIcon.WATER, 3, false),
                TodayHabitUi(4, "Meditate", HabitIcon.MEDITATE, 0, false),
                TodayHabitUi(5, "Code 1hr", HabitIcon.CODE, 8, false)
            ),
            completedCount = 2,
            progress = 0.4f
        )
    )
}

@Preview(name = "No habits", device = "spec:width=375dp,height=700dp")
@Composable
private fun TodayScreenNoHabitsPreview() {
    TodayScreenPreview(content = TodayContent.NoHabits)
}

@Preview(name = "Rest day", device = "spec:width=375dp,height=700dp")
@Composable
private fun TodayScreenRestDayPreview() {
    TodayScreenPreview(content = TodayContent.RestDay)
}
