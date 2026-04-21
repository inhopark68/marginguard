package com.marginguard.domain.usecase

import com.marginguard.domain.model.Portfolio
import com.marginguard.domain.model.Position
import com.marginguard.domain.model.ShockScenario
import com.marginguard.domain.model.SurvivalResult
import com.marginguard.domain.model.SurvivalRiskLevel
import com.marginguard.domain.repository.SettingsRepository
import javax.inject.Inject
import kotlin.math.roundToInt

class CalculateSurvivalScoreUseCase @Inject constructor(
    private val simulateShockScenarioUseCase: SimulateShockScenarioUseCase,
    private val settingsRepository: SettingsRepository
) {
    operator fun invoke(portfolio: Portfolio, positions: List<Position>): SurvivalResult {
        var maxBufferPercent = 0.0

        for (shock in 1..30) {
            val simulatedPnl = simulateShockScenarioUseCase(
                positions = positions,
                scenario = ShockScenario(shockPercent = -shock.toDouble())
            )

            val simulatedAvailableMargin =
                portfolio.totalAsset - portfolio.usedMargin + simulatedPnl + portfolio.bonusBalance

            if (simulatedAvailableMargin > 0) maxBufferPercent = shock.toDouble() else break
        }

        val score = ((maxBufferPercent / 30.0) * 100.0).roundToInt().coerceIn(0, 100)
        val settings = settingsRepository.currentSettings()
        val level = when {
            score >= settings.survivalCautionThreshold -> SurvivalRiskLevel.SAFE
            score >= settings.survivalDangerThreshold -> SurvivalRiskLevel.CAUTION
            score > settings.survivalCriticalThreshold -> SurvivalRiskLevel.DANGER
            else -> SurvivalRiskLevel.CRITICAL
        }
        val message = when (level) {
            SurvivalRiskLevel.SAFE -> "생존 여유가 충분합니다."
            SurvivalRiskLevel.CAUTION -> "경계 구간입니다. 일부 익절 또는 비중 축소를 검토하세요."
            SurvivalRiskLevel.DANGER -> "위험 구간입니다. 변동성 큰 포지션을 우선 감축하세요."
            SurvivalRiskLevel.CRITICAL -> "비상 구간입니다. 즉시 포지션 감축 또는 증거금 확보를 검토하세요."
        }

        return SurvivalResult(score, level, maxBufferPercent, message)
    }
}
