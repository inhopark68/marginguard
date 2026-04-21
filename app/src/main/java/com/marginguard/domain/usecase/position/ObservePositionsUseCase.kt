package com.marginguard.domain.usecase.position

import com.marginguard.domain.model.Position
import com.marginguard.domain.repository.PortfolioRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class ObservePositionsUseCase @Inject constructor(
    private val portfolioRepository: PortfolioRepository
) {
    operator fun invoke(): Flow<List<Position>> {
        return portfolioRepository.observePositions()
    }
}