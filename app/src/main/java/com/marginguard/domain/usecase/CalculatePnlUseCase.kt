package com.marginguard.domain.usecase

import com.marginguard.domain.model.Position
import com.marginguard.domain.model.PositionSide
import javax.inject.Inject

class CalculatePnlUseCase @Inject constructor() {
    operator fun invoke(position: Position): Double {
        return when (position.side) {
            PositionSide.LONG -> (position.markPrice - position.entryPrice) * position.quantity
            PositionSide.SHORT -> (position.entryPrice - position.markPrice) * position.quantity
        }
    }
}
