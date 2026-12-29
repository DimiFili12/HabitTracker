package com.plcoding.habittracker.core.data.habit

import android.database.sqlite.SQLiteConstraintException
import android.database.sqlite.SQLiteFullException
import com.plcoding.habittracker.core.database.HabitDao
import com.plcoding.habittracker.core.database.entity.HabitCompletionEntity
import com.plcoding.habittracker.core.database.entity.HabitEntity
import com.plcoding.habittracker.core.domain.habit.Habit
import com.plcoding.habittracker.core.domain.habit.HabitIcon
import com.plcoding.habittracker.core.domain.habit.HabitLocalDataSource
import com.plcoding.habittracker.core.domain.habit.HabitSchedule
import com.plcoding.habittracker.core.domain.util.DataError
import com.plcoding.habittracker.core.domain.util.EmptyResult
import com.plcoding.habittracker.core.domain.util.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import java.time.DayOfWeek
import java.time.LocalDate

class RoomHabitDataSource(
    private val habitDao: HabitDao
) : HabitLocalDataSource {

    override fun observeHabits(): Flow<List<Habit>> {
        return habitDao.observeHabits()
            .map { habits -> habits.map { it.toHabit() } }
            .flowOn(Dispatchers.Default)
    }

    override suspend fun getHabit(id: Long): Result<Habit, DataError.Local> = safeDbCall {
        when (val habit = habitDao.getHabit(id)) {
            null -> Result.Error(DataError.Local.NOT_FOUND)
            else -> Result.Success(habit.toHabit())
        }
    }

    override suspend fun createHabit(
        name: String,
        icon: HabitIcon,
        days: Set<DayOfWeek>,
        today: LocalDate
    ): EmptyResult<DataError.Local> = safeDbCall {
        val habit = HabitEntity(name = name, icon = icon.id, createdDate = today)
        val schedule = HabitSchedule(effectiveFrom = today, days = days)
        habitDao.createHabit(habit, schedule.toHabitScheduleEntity(habit.id))
        Result.Success(Unit)
    }

    override suspend fun updateHabit(
        id: Long,
        name: String,
        icon: HabitIcon,
        days: Set<DayOfWeek>,
        today: LocalDate
    ): EmptyResult<DataError.Local> = safeDbCall {
        val schedule = HabitSchedule(effectiveFrom = today, days = days)
        val wasFound = habitDao.updateHabit(name, icon.id, schedule.toHabitScheduleEntity(id))
        successIfFound(wasFound)
    }

    override suspend fun deleteHabit(id: Long): EmptyResult<DataError.Local> = safeDbCall {
        successIfFound(habitDao.deleteHabit(id) > 0)
    }

    override suspend fun setCompleted(
        id: Long,
        date: LocalDate,
        isCompleted: Boolean
    ): EmptyResult<DataError.Local> = safeDbCall {
        if (isCompleted) {
            try {
                habitDao.insertCompletion(HabitCompletionEntity(habitId = id, date = date))
            } catch (_: SQLiteConstraintException) {
                // Duplicates are ignored, so only the foreign key to the habit can fail.
                return@safeDbCall Result.Error(DataError.Local.NOT_FOUND)
            }
        } else {
            habitDao.deleteCompletion(habitId = id, date = date)
        }
        Result.Success(Unit)
    }

    private fun successIfFound(wasFound: Boolean): EmptyResult<DataError.Local> {
        return if (wasFound) Result.Success(Unit) else Result.Error(DataError.Local.NOT_FOUND)
    }

    private suspend inline fun <T> safeDbCall(
        block: () -> Result<T, DataError.Local>
    ): Result<T, DataError.Local> {
        return try {
            block()
        } catch (_: SQLiteFullException) {
            Result.Error(DataError.Local.DISK_FULL)
        } catch (e: Exception) {
            currentCoroutineContext().ensureActive()
            e.printStackTrace()
            Result.Error(DataError.Local.UNKNOWN)
        }
    }
}
