package com.marginguard.domain.usecase

import com.marginguard.domain.model.Position
import com.marginguard.domain.model.PositionSide
import com.marginguard.domain.model.ShockScenario
import javax.inject.Inject

class SimulateShockScenarioUseCase @Inject constructor() {

    private val betaMap = mapOf(
        "BTCUSDT" to 1.0,
        "ETHUSDT" to 1.2,
        "SOLUSDT" to 1.8
    )

    operator fun invoke(positions: List<Position>, scenario: ShockScenario): Double {
        return positions.sumOf { position ->
            val beta = betaMap[position.symbol] ?: 1.5
            val estimatedMovePercent = scenario.shockPercent * beta
            val shockedPrice = position.markPrice * (1 + estimatedMovePercent / 100.0)

            when (position.side) {
                PositionSide.LONG -> (shockedPrice - position.entryPrice) * position.quantity
                PositionSide.SHORT -> (position.entryPrice - shockedPrice) * position.quantity
            }
        }
    }
}
