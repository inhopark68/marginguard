package com.marginguard.domain.usecase

import com.marginguard.domain.model.AlertHistory
import com.marginguard.domain.model.ScenarioAlert
import com.marginguard.domain.repository.SettingsRepository
import javax.inject.Inject

class ShouldTriggerAlertUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {
    operator fun invoke(
        alert: ScenarioAlert,
        lastHistory: AlertHistory?,
        now: Long = System.currentTimeMillis()
    ): Boolean {
        if (!alert.isActive) return false
        if (lastHistory == null) return true
        if (!alert.repeatEnabled) return false

        val cooldownMillis = settingsRepository.currentSettings().survivalAlertCooldownMinutes * 60_000L
        return now - lastHistory.triggeredAt >= cooldownMillis
    }
}
