package com.plcoding.habittracker

import android.app.Application
import com.plcoding.habittracker.core.data.di.coreDataModule
import com.plcoding.habittracker.feature.habiteditor.presentation.di.habitEditorPresentationModule
import com.plcoding.habittracker.feature.stats.presentation.di.statsPresentationModule
import com.plcoding.habittracker.feature.today.presentation.di.todayPresentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class HabitTrackerApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@HabitTrackerApp)
            modules(
                coreDataModule,
                todayPresentationModule,
                statsPresentationModule,
                habitEditorPresentationModule
            )
        }
    }
}
