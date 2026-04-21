package com.marginguard.domain.usecase.portfolio

import com.marginguard.domain.model.Portfolio
import com.marginguard.domain.repository.PortfolioRepository
import javax.inject.Inject

class EnsureDefaultPortfolioUseCase @Inject constructor(
    private val portfolioRepository: PortfolioRepository
) {
    suspend operator fun invoke() {
        val currentPortfolio = portfolioRepository.getPortfolio()
        if (currentPortfolio == null) {
            portfolioRepository.upsertPortfolio(
                Portfolio(
                    id = 1L,
                    totalAsset = 0.0,
                    availableMargin = 0.0,
                    usedMargin = 0.0,
                    bonusBalance = 0.0
                )
            )
        }
    }
}