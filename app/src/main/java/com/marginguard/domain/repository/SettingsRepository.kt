package com.marginguard.domain.repository

import com.marginguard.domain.model.AppSettings
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun observeSettings(): Flow<AppSettings>
    fun currentSettings(): AppSettings
    suspend fun updateSurvivalThresholds(caution: Int, danger: Int, critical: Int)
    suspend fun updateSurvivalAlertCooldownMinutes(minutes: Int)
    suspend fun updateDefaultSnoozeMinutes(minutes: Int)
}
