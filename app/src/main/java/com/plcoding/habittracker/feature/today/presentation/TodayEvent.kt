package com.plcoding.habittracker.feature.today.presentation

import com.plcoding.habittracker.core.presentation.util.UiText

sealed interface TodayEvent {
    data class ShowSnackbar(val message: UiText) : TodayEvent
}
