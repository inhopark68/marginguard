package com.marginguard.domain.usecase

import com.marginguard.domain.model.SurvivalRiskLevel
import com.marginguard.domain.model.SurvivalStatusSnapshot
import javax.inject.Inject
import com.marginguard.domain.model.Position

class DetectRiskLevelDropUseCase @Inject constructor() {
    operator fun invoke(previous: SurvivalStatusSnapshot?, current: SurvivalStatusSnapshot): Boolean {
        if (previous == null) return false
        return rank(current.level) > rank(previous.level)
    }

    private fun rank(level: SurvivalRiskLevel): Int = when (level) {
        SurvivalRiskLevel.SAFE -> 0
        SurvivalRiskLevel.CAUTION -> 1
        SurvivalRiskLevel.DANGER -> 2
        SurvivalRiskLevel.CRITICAL -> 3
    }
}
