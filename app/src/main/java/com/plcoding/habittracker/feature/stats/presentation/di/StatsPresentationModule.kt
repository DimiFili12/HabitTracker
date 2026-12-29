package com.plcoding.habittracker.feature.stats.presentation.di

import com.plcoding.habittracker.feature.stats.presentation.StatsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val statsPresentationModule = module {
    viewModelOf(::StatsViewModel)
}
