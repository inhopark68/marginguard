package com.marginguard.domain.usecase

import com.marginguard.domain.model.Position
import com.marginguard.domain.model.SurvivalResult
import com.marginguard.domain.model.SurvivalRiskLevel
import kotlin.math.abs
import javax.inject.Inject

class BuildSurvivalWarningMessageUseCase @Inject constructor() {
    operator fun invoke(result: SurvivalResult, positions: List<Position>): String {
        val riskySymbol = positions.maxByOrNull { abs(it.quantity * it.markPrice) }?.symbol
        val action = when (result.level) {
            SurvivalRiskLevel.SAFE -> "현재 포지션 유지 가능."
            SurvivalRiskLevel.CAUTION -> "${riskySymbol ?: "변동성 큰 포지션"} 일부 축소 검토."
            SurvivalRiskLevel.DANGER -> "${riskySymbol ?: "고변동성 포지션"} 우선 감축 권장."
            SurvivalRiskLevel.CRITICAL -> "즉시 포지션 감축 또는 증거금 확보 검토."
        }

        return """
            생존 지수 ${result.score}
            BTC 약 ${"%.1f".format(result.bufferPercent)}% 하락 시 마진 압박 가능
            $action
        """.trimIndent()
    }
}