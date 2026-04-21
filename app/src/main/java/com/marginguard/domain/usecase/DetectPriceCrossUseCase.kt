package com.marginguard.domain.usecase

import javax.inject.Inject

class DetectPriceCrossUseCase @Inject constructor() {

    fun isCrossUp(
        previousPrice: Double,
        currentPrice: Double,
        targetPrice: Double
    ): Boolean {
        return previousPrice < targetPrice && currentPrice >= targetPrice
    }

    fun isCrossDown(
        previousPrice: Double,
        currentPrice: Double,
        targetPrice: Double
    ): Boolean {
        return previousPrice > targetPrice && currentPrice <= targetPrice
    }
}