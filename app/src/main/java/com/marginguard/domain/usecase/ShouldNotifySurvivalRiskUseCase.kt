package com.marginguard.domain.usecase

import com.marginguard.domain.model.SurvivalStatusSnapshot
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ShouldNotifySurvivalRiskUseCase @Inject constructor() {
    companion object {
        private const val COOLDOWN_MILLIS = 5 * 60 * 1000L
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
        val cooldownPassed = now - lastNotifiedAt >= COOLDOWN_MILLIS
        return scoreDropEnough && cooldownPassed
    }

    fun markNotified(now: Long = System.currentTimeMillis()) {
        lastNotifiedAt = now
    }
}
