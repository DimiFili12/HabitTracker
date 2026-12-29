package com.plcoding.habittracker.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.plcoding.habittracker.core.database.entity.HabitCompletionEntity
import com.plcoding.habittracker.core.database.entity.HabitEntity
import com.plcoding.habittracker.core.database.entity.HabitScheduleEntity

@Database(
    entities = [
        HabitEntity::class,
        HabitScheduleEntity::class,
        HabitCompletionEntity::class
    ],
    version = 1
)
@TypeConverters(LocalDateConverter::class)
abstract class HabitTrackerDatabase : RoomDatabase() {
    abstract val habitDao: HabitDao

    companion object {
        const val DB_NAME = "habit_tracker.db"
    }
}
