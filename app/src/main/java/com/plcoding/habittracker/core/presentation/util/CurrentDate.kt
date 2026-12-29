package com.plcoding.habittracker.core.presentation.util

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flow
import java.time.LocalDate
import kotlin.time.Duration.Companion.seconds

/** Polls, because delays don't progress in deep sleep and the time zone can change at any time. */
fun observeCurrentDate(): Flow<LocalDate> = flow {
    while (true) {
        emit(LocalDate.now())
        delay(10.seconds)
    }
}.distinctUntilChanged()
