package com.plcoding.habittracker.feature.habiteditor.presentation.di

import com.plcoding.habittracker.feature.habiteditor.presentation.HabitEditorViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val habitEditorPresentationModule = module {
    viewModelOf(::HabitEditorViewModel)
}
