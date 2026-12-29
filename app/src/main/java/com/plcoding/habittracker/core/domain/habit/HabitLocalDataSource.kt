package com.plcoding.habittracker.core.domain.habit

import com.plcoding.habittracker.core.domain.util.DataError
import com.plcoding.habittracker.core.domain.util.EmptyResult
import com.plcoding.habittracker.core.domain.util.Result
import kotlinx.coroutines.flow.Flow
import java.time.DayOfWeek
import java.time.LocalDate

interface HabitLocalDataSource {
    /** Emits all habits, newest first. */
    fun observeHabits(): Flow<List<Habit>>

    suspend fun getHabit(id: Long): Result<Habit, DataError.Local>

    suspend fun createHabit(
        name: String,
        icon: HabitIcon,
        days: Set<DayOfWeek>,
        today: LocalDate
    ): EmptyResult<DataError.Local>

    /** Changed [days] apply from [today] onwards; earlier dates keep their previous schedule. */
    suspend fun updateHabit(
        id: Long,
        name: String,
        icon: HabitIcon,
        days: Set<DayOfWeek>,
        today: LocalDate
    ): EmptyResult<DataError.Local>

    suspend fun deleteHabit(id: Long): EmptyResult<DataError.Local>

    suspend fun setCompleted(
        id: Long,
        date: LocalDate,
        isCompleted: Boolean
    ): EmptyResult<DataError.Local>
}
