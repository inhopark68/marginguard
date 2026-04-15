package com.marginguard.di

import com.marginguard.domain.notification.AlertNotifier
import com.marginguard.domain.notification.SurvivalRiskNotifier
import com.marginguard.service.notification.AlertNotifierImpl
import com.marginguard.service.notification.SurvivalRiskNotifierImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NotificationModule {
    @Binds @Singleton abstract fun bindAlertNotifier(impl: AlertNotifierImpl): AlertNotifier
    @Binds @Singleton abstract fun bindSurvivalRiskNotifier(impl: SurvivalRiskNotifierImpl): SurvivalRiskNotifier
}
