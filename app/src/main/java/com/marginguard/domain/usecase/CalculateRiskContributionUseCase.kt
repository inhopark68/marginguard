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
                "LONG" -> position.markPrice * (1 - stressMovePercent / 100.0)
                "SHORT" -> position.markPrice * (1 + stressMovePercent / 100.0)
                else -> return@mapNotNull null
            }

            val pnlDelta = when (position.side) {
                "LONG" -> (stressedPrice - position.markPrice) * position.quantity
                "SHORT" -> (position.markPrice - stressedPrice) * position.quantity
                else -> return@mapNotNull null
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
                val sideEnum = when (position.side) {
                    "LONG" -> PositionSide.LONG
                    "SHORT" -> PositionSide.SHORT
                    else -> PositionSide.LONG
                }

                RiskContribution(
                    symbol = position.symbol,
                    side = sideEnum,
                    estimatedLoss = estimatedLoss,
                    contributionPercent = estimatedLoss / totalLoss * 100.0,
                    stressMovePercent = stressMovePercent
                )
            }
            .sortedByDescending { it.estimatedLoss }
    }
}