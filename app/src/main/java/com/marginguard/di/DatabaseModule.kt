package com.marginguard.di

import android.content.Context
import androidx.room.Room
import com.marginguard.data.local.AppDatabase
import com.marginguard.data.local.dao.AlertHistoryDao
import com.marginguard.data.local.dao.PortfolioDao
import com.marginguard.data.local.dao.PositionDao
import com.marginguard.data.local.dao.ScenarioAlertDao
import com.marginguard.data.local.dao.StrategyDao
import com.marginguard.data.local.migration.AppMigrations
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
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "app_database"
        )
            .addMigrations(AppMigrations.MIGRATION_1_2)
            .build()
    }

    @Provides
    fun provideStrategyDao(database: AppDatabase): StrategyDao = database.strategyDao()

    @Provides
    fun provideAlertHistoryDao(database: AppDatabase): AlertHistoryDao = database.alertHistoryDao()

    @Provides
    fun providePortfolioDao(database: AppDatabase): PortfolioDao = database.portfolioDao()

    @Provides
    fun providePositionDao(database: AppDatabase): PositionDao = database.positionDao()

    @Provides
    fun provideScenarioAlertDao(database: AppDatabase): ScenarioAlertDao = database.scenarioAlertDao()
}