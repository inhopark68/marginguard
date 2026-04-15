package com.marginguard.data.repository

import com.marginguard.data.local.dao.PortfolioDao
import com.marginguard.data.local.dao.PositionDao
import com.marginguard.domain.model.Portfolio
import com.marginguard.domain.model.Position
import com.marginguard.domain.repository.PortfolioRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PortfolioRepositoryImpl @Inject constructor(
    private val positionDao: PositionDao,
    private val portfolioDao: PortfolioDao
) : PortfolioRepository {

    override fun observePositions(): Flow<List<Position>> =
        positionDao.observePositions().map { list -> list.map { it.toDomain() } }

    override fun observePortfolio(): Flow<Portfolio> =
        portfolioDao.observePortfolio().map { entity ->
            entity?.toDomain() ?: Portfolio()
        }

    override suspend fun insertPosition(position: Position) {
        positionDao.insert(position.toEntity())
    }

    override suspend fun updatePosition(position: Position) {
        positionDao.update(position.toEntity())
    }

    override suspend fun deletePosition(positionId: Long) {
        positionDao.delete(positionId)
    }

    override suspend fun updateMarkPrice(symbol: String, markPrice: Double) {
        positionDao.updateMarkPrice(symbol, markPrice)
    }

    override suspend fun savePortfolio(portfolio: Portfolio) {
        portfolioDao.upsert(portfolio.toEntity())
    }
}
