package com.marginguard.di

import com.marginguard.data.repository.AlertRepositoryImpl
import com.marginguard.data.repository.PortfolioRepositoryImpl
import com.marginguard.data.repository.PriceRepositoryImpl
import com.marginguard.domain.repository.AlertRepository
import com.marginguard.domain.repository.PortfolioRepository
import com.marginguard.domain.repository.PriceRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindPortfolioRepository(impl: PortfolioRepositoryImpl): PortfolioRepository
    @Binds @Singleton abstract fun bindAlertRepository(impl: AlertRepositoryImpl): AlertRepository
    @Binds @Singleton abstract fun bindPriceRepository(impl: PriceRepositoryImpl): PriceRepository
}
