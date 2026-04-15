package com.marginguard.domain.usecase

import com.marginguard.domain.model.Portfolio
import com.marginguard.domain.model.Position
import javax.inject.Inject

class CalculateAvailableMarginUseCase @Inject constructor(
    private val calculatePnlUseCase: CalculatePnlUseCase
) {
    operator fun invoke(portfolio: Portfolio, positions: List<Position>): Double {
        val totalUnrealizedPnl = positions.sumOf { calculatePnlUseCase(it) }
        return portfolio.totalAsset - portfolio.usedMargin + totalUnrealizedPnl + portfolio.bonusBalance
    }
}
