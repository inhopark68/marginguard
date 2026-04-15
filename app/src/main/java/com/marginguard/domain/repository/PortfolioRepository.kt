package com.marginguard.domain.repository

import com.marginguard.domain.model.Portfolio
import com.marginguard.domain.model.Position
import kotlinx.coroutines.flow.Flow

interface PortfolioRepository {
    fun observePositions(): Flow<List<Position>>
    fun observePortfolio(): Flow<Portfolio>

    suspend fun insertPosition(position: Position)
    suspend fun updatePosition(position: Position)
    suspend fun deletePosition(positionId: Long)

    suspend fun updateMarkPrice(symbol: String, markPrice: Double)
    suspend fun savePortfolio(portfolio: Portfolio)
}
