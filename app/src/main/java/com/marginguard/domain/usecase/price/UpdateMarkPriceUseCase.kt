package com.marginguard.domain.usecase.price

import com.marginguard.domain.repository.PriceRepository
import javax.inject.Inject

class UpdateMarkPriceUseCase @Inject constructor(
    private val priceRepository: PriceRepository
) {
    suspend operator fun invoke(symbol: String, markPrice: Double) {
        priceRepository.updateMarkPrice(symbol, markPrice)
    }
}