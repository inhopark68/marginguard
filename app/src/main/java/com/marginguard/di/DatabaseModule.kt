package com.marginguard.di

import android.content.Context
import androidx.room.Room
import com.marginguard.data.local.AppDatabase
import com.marginguard.data.local.dao.AlertHistoryDao
import com.marginguard.data.local.dao.PortfolioDao
import com.marginguard.data.local.dao.PositionDao
import com.marginguard.data.local.dao.ScenarioAlertDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "margin_guard.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun providePositionDao(database: AppDatabase): PositionDao = database.positionDao()
    @Provides fun providePortfolioDao(database: AppDatabase): PortfolioDao = database.portfolioDao()
    @Provides fun provideScenarioAlertDao(database: AppDatabase): ScenarioAlertDao = database.scenarioAlertDao()
    @Provides fun provideAlertHistoryDao(database: AppDatabase): AlertHistoryDao = database.alertHistoryDao()
}
