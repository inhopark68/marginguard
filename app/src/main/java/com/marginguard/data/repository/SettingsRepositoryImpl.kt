package com.marginguard.data.repository

import com.marginguard.domain.model.AppSettings
import com.marginguard.domain.repository.SettingsRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class SettingsRepositoryImpl @Inject constructor() : SettingsRepository {

    private val fakeSettings = MutableStateFlow(AppSettings())

    override fun observeSettings(): Flow<AppSettings> {
        return fakeSettings
    }

    override fun currentSettings(): AppSettings {
        return fakeSettings.value
    }

    override suspend fun updateSurvivalThresholds(
        caution: Int,
        danger: Int,
        critical: Int
    ) {
        fakeSettings.value = fakeSettings.value.copy(
            survivalCautionThreshold = caution,
            survivalDangerThreshold = danger,
            survivalCriticalThreshold = critical
        )
    }

    override suspend fun updateSurvivalAlertCooldownMinutes(minutes: Int) {
        fakeSettings.value = fakeSettings.value.copy(
            survivalAlertCooldownMinutes = minutes
        )
    }

    override suspend fun updateDefaultSnoozeMinutes(minutes: Int) {
        fakeSettings.value = fakeSettings.value.copy(
            defaultSnoozeMinutes = minutes
        )
    }
}