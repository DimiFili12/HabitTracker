package com.plcoding.habittracker.feature.today.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.plcoding.habittracker.core.domain.habit.Habit
import com.plcoding.habittracker.core.domain.habit.HabitLocalDataSource
import com.plcoding.habittracker.core.domain.habit.dayProgress
import com.plcoding.habittracker.core.domain.habit.isScheduledOn
import com.plcoding.habittracker.core.domain.util.onFailure
import com.plcoding.habittracker.core.presentation.util.observeCurrentDate
import com.plcoding.habittracker.core.presentation.util.toUiText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

class TodayViewModel(
    private val habitDataSource: HabitLocalDataSource
) : ViewModel() {

    private val datedState = combine(
        observeCurrentDate(),
        habitDataSource.observeHabits()
    ) { today, habits -> today to habits.toTodayState(today) }
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000L), null)

    val state = datedState
        .map { it?.second ?: TodayState() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000L), TodayState())

    private val _events = Channel<TodayEvent>()
    val events = _events.receiveAsFlow()

    fun onAction(action: TodayAction) {
        when (action) {
            is TodayAction.OnHabitCheckedChange -> setCompleted(action.habitId, action.isCompleted)
        }
    }

    private fun setCompleted(habitId: Long, isCompleted: Boolean) {
        // The date on screen, which can briefly differ from the actual one around midnight.
        val date = datedState.value?.first ?: return
        viewModelScope.launch {
            habitDataSource.setCompleted(habitId, date, isCompleted)
                .onFailure { _events.send(TodayEvent.ShowSnackbar(it.toUiText())) }
        }
    }

    private fun List<Habit>.toTodayState(today: LocalDate): TodayState {
        val scheduled = filter { it.isScheduledOn(today) }
        val progress = dayProgress(today)
        return TodayState(
            formattedDate = DATE_FORMATTER.format(today),
            content = when {
                isEmpty() -> TodayContent.NoHabits
                scheduled.isEmpty() -> TodayContent.RestDay
                else -> TodayContent.Habits(
                    habits = scheduled.map { it.toTodayHabitUi(today) },
                    completedCount = progress.completed,
                    progress = progress.ratio
                )
            }
        )
    }

    private companion object {
        // The app's texts are only available in English.
        val DATE_FORMATTER: DateTimeFormatter =
            DateTimeFormatter.ofPattern("EEEE, MMMM d", Locale.ENGLISH)
    }
}
