package com.marginguard.di

import com.marginguard.data.repository.AlertRepositoryImpl
import com.marginguard.data.repository.PortfolioRepositoryImpl
import com.marginguard.data.repository.PriceRepositoryImpl
import com.marginguard.data.repository.SettingsRepositoryImpl
import com.marginguard.data.repository.StrategyRepositoryImpl
import com.marginguard.domain.repository.AlertRepository
import com.marginguard.domain.repository.PortfolioRepository
import com.marginguard.domain.repository.PriceRepository
import com.marginguard.domain.repository.SettingsRepository
import com.marginguard.domain.repository.StrategyRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindPortfolioRepository(
        impl: PortfolioRepositoryImpl
    ): PortfolioRepository

    @Binds
    @Singleton
    abstract fun bindAlertRepository(
        impl: AlertRepositoryImpl
    ): AlertRepository

    @Binds
    @Singleton
    abstract fun bindPriceRepository(
        impl: PriceRepositoryImpl
    ): PriceRepository

    @Binds
    @Singleton
    abstract fun bindSettingsRepository(
        impl: SettingsRepositoryImpl
    ): SettingsRepository

    @Binds
    @Singleton
    abstract fun bindStrategyRepository(
        impl: StrategyRepositoryImpl
    ): StrategyRepository
}