package com.plcoding.habittracker.feature.today.presentation.di

import com.plcoding.habittracker.feature.today.presentation.TodayViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val todayPresentationModule = module {
    viewModelOf(::TodayViewModel)
}
