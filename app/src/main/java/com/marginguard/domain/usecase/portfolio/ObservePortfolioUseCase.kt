package com.marginguard.domain.usecase.portfolio

import com.marginguard.domain.model.Portfolio
import com.marginguard.domain.repository.PortfolioRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class ObservePortfolioUseCase @Inject constructor(
    private val portfolioRepository: PortfolioRepository
) {
    operator fun invoke(): Flow<Portfolio?> {
        return portfolioRepository.observePortfolio()
    }
}