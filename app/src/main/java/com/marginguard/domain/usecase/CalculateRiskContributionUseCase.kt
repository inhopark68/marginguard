package com.marginguard.domain.usecase

import com.marginguard.domain.model.Position
import com.marginguard.domain.model.PositionSide
import com.marginguard.domain.model.RiskContribution
import javax.inject.Inject
import kotlin.math.abs

class CalculateRiskContributionUseCase @Inject constructor() {

    private val betaMap = mapOf(
        "BTCUSDT" to 1.0,
        "ETHUSDT" to 1.2,
        "SOLUSDT" to 1.8
    )

    operator fun invoke(
        positions: List<Position>,
        baseShockPercent: Double = 5.0
    ): List<RiskContribution> {
        if (positions.isEmpty()) return emptyList()

        val raw = positions.mapNotNull { position ->
            val beta = betaMap[position.symbol] ?: 1.5
            val stressMovePercent = baseShockPercent * beta
            val stressedPrice = when (position.side) {
                PositionSide.LONG -> position.markPrice * (1 - stressMovePercent / 100.0)
                PositionSide.SHORT -> position.markPrice * (1 + stressMovePercent / 100.0)
            }

            val pnlDelta = when (position.side) {
                PositionSide.LONG -> (stressedPrice - position.markPrice) * position.quantity
                PositionSide.SHORT -> (position.markPrice - stressedPrice) * position.quantity
            }

            val estimatedLoss = abs(pnlDelta).takeIf { pnlDelta < 0 } ?: 0.0
            if (estimatedLoss <= 0.0) {
                null
            } else {
                Triple(position, estimatedLoss, stressMovePercent)
            }
        }

        val totalLoss = raw.sumOf { it.second }
        if (totalLoss <= 0.0) return emptyList()

        return raw
            .map { (position, estimatedLoss, stressMovePercent) ->
                RiskContribution(
                    symbol = position.symbol,
                    side = position.side,
                    estimatedLoss = estimatedLoss,
                    contributionPercent = estimatedLoss / totalLoss * 100.0,
                    stressMovePercent = stressMovePercent
                )
            }
            .sortedByDescending { it.estimatedLoss }
    }
}
