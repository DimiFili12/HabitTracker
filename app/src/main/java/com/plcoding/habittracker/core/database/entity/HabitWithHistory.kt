package com.plcoding.habittracker.core.database.entity

import androidx.room.Embedded
import androidx.room.Relation

data class HabitWithHistory(
    @Embedded val habit: HabitEntity,
    @Relation(parentColumn = "id", entityColumn = "habit_id")
    val schedules: List<HabitScheduleEntity>,
    @Relation(parentColumn = "id", entityColumn = "habit_id")
    val completions: List<HabitCompletionEntity>
)
