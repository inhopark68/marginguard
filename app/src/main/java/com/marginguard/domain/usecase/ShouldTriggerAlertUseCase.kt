package com.marginguard.domain.usecase

import com.marginguard.domain.model.AlertHistory
import com.marginguard.domain.model.ScenarioAlert
import javax.inject.Inject

class ShouldTriggerAlertUseCase @Inject constructor() {
    companion object {
        private const val DEFAULT_COOLDOWN_MILLIS = 3 * 60 * 1000L
    }

    operator fun invoke(
        alert: ScenarioAlert,
        lastHistory: AlertHistory?,
        now: Long = System.currentTimeMillis()
    ): Boolean {
        if (!alert.isActive) return false
        if (lastHistory == null) return true
        if (!alert.repeatEnabled) return false
        return now - lastHistory.triggeredAt >= DEFAULT_COOLDOWN_MILLIS
    }
}
