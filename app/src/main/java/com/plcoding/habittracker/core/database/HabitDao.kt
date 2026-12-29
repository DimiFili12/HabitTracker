package com.plcoding.habittracker.core.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.plcoding.habittracker.core.database.entity.HabitCompletionEntity
import com.plcoding.habittracker.core.database.entity.HabitEntity
import com.plcoding.habittracker.core.database.entity.HabitScheduleEntity
import com.plcoding.habittracker.core.database.entity.HabitWithHistory
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

@Dao
interface HabitDao {
    @Transaction
    @Query("SELECT * FROM habits ORDER BY created_date DESC, id DESC")
    fun observeHabits(): Flow<List<HabitWithHistory>>

    @Transaction
    @Query("SELECT * FROM habits WHERE id = :id")
    suspend fun getHabit(id: Long): HabitWithHistory?

    @Insert
    suspend fun insertHabit(habit: HabitEntity): Long

    @Query("UPDATE habits SET name = :name, icon = :icon WHERE id = :id")
    suspend fun updateNameAndIcon(id: Long, name: String, icon: String): Int

    @Query("DELETE FROM habits WHERE id = :id")
    suspend fun deleteHabit(id: Long): Int

    @Query("SELECT * FROM habit_schedules WHERE habit_id = :habitId ORDER BY effective_from DESC LIMIT 1")
    suspend fun getLatestSchedule(habitId: Long): HabitScheduleEntity?

    @Upsert
    suspend fun upsertSchedule(schedule: HabitScheduleEntity)

    @Query("DELETE FROM habit_schedules WHERE habit_id = :habitId AND effective_from > :date")
    suspend fun deleteSchedulesAfter(habitId: Long, date: LocalDate)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCompletion(completion: HabitCompletionEntity)

    @Query("DELETE FROM habit_completions WHERE habit_id = :habitId AND date = :date")
    suspend fun deleteCompletion(habitId: Long, date: LocalDate)

    /** The generated habit id replaces the one in [schedule]. */
    @Transaction
    suspend fun createHabit(habit: HabitEntity, schedule: HabitScheduleEntity) {
        val id = insertHabit(habit)
        upsertSchedule(schedule.copy(habitId = id))
    }

    /** Returns false if the habit doesn't exist. */
    @Transaction
    suspend fun updateHabit(name: String, icon: String, schedule: HabitScheduleEntity): Boolean {
        val habitId = schedule.habitId
        if (updateNameAndIcon(habitId, name, icon) == 0) return false

        val latest = getLatestSchedule(habitId)
        val hasSameDays = latest?.copy(effectiveFrom = schedule.effectiveFrom) == schedule
        if (!hasSameDays) {
            // Later rows only exist if the device date moved back, and would override this edit.
            deleteSchedulesAfter(habitId, schedule.effectiveFrom)
            upsertSchedule(schedule)
        }
        return true
    }
}
