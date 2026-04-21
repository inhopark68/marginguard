package com.marginguard.domain.usecase

import com.marginguard.domain.model.Position
import javax.inject.Inject

class CalculatePnlUseCase @Inject constructor() {
    operator fun invoke(position: Position): Double {
        return when (position.side) {
            "LONG" -> (position.markPrice - position.entryPrice) * position.quantity
            "SHORT" -> (position.entryPrice - position.markPrice) * position.quantity
            else -> 0.0
        }
    }
}