package com.plcoding.habittracker.core.data.di

import androidx.room.Room
import com.plcoding.habittracker.core.data.habit.RoomHabitDataSource
import com.plcoding.habittracker.core.database.HabitTrackerDatabase
import com.plcoding.habittracker.core.domain.habit.HabitLocalDataSource
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val coreDataModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            HabitTrackerDatabase::class.java,
            HabitTrackerDatabase.DB_NAME
        ).build()
    }
    single { get<HabitTrackerDatabase>().habitDao }
    singleOf(::RoomHabitDataSource) { bind<HabitLocalDataSource>() }
}
