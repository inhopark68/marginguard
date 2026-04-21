package com.marginguard.domain.usecase

import com.marginguard.domain.model.SurvivalStatusSnapshot
import com.marginguard.domain.repository.SettingsRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ShouldNotifySurvivalRiskUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {
    companion object {
        private const val MIN_SCORE_DROP = 5
    }

    private var lastNotifiedAt: Long = 0L

    operator fun invoke(
        previous: SurvivalStatusSnapshot?,
        current: SurvivalStatusSnapshot,
        now: Long = System.currentTimeMillis()
    ): Boolean {
        if (previous == null) return false
        val scoreDropEnough = (previous.score - current.score) >= MIN_SCORE_DROP
        val cooldownMillis = settingsRepository.currentSettings().survivalAlertCooldownMinutes * 60 * 1000L
        val cooldownPassed = now - lastNotifiedAt >= cooldownMillis
        return scoreDropEnough && cooldownPassed
    }

    fun markNotified(now: Long = System.currentTimeMillis()) {
        lastNotifiedAt = now
    }
}
