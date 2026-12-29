package com.plcoding.habittracker.feature.habiteditor.presentation

import android.os.Bundle
import androidx.core.os.bundleOf
import com.plcoding.habittracker.core.domain.habit.Habit
import com.plcoding.habittracker.core.domain.habit.HabitIcon
import java.time.DayOfWeek

/** The user's input. */
data class HabitForm(
    val name: String = "",
    val icon: HabitIcon = HabitIcon.RUN,
    val days: Set<DayOfWeek> = DayOfWeek.entries.toSet()
)

fun Habit.toHabitForm(): HabitForm = HabitForm(
    name = name,
    icon = icon,
    days = currentDays
)

fun HabitForm.toBundle(): Bundle = bundleOf(
    KEY_NAME to name,
    KEY_ICON to icon.id,
    KEY_DAYS to days.map { it.value }.toIntArray()
)

fun Bundle.toHabitForm(): HabitForm = HabitForm(
    name = getString(KEY_NAME).orEmpty(),
    icon = HabitIcon.entries.find { it.id == getString(KEY_ICON) } ?: HabitIcon.RUN,
    days = getIntArray(KEY_DAYS)?.map { DayOfWeek.of(it) }.orEmpty().toSet()
)

private const val KEY_NAME = "name"
private const val KEY_ICON = "icon"
private const val KEY_DAYS = "days"
