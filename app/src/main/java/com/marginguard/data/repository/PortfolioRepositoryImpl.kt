package com.marginguard.data.repository

import com.marginguard.data.local.dao.PortfolioDao
import com.marginguard.data.local.dao.PositionDao
import com.marginguard.data.local.entity.PortfolioEntity
import com.marginguard.data.mapper.toDomain
import com.marginguard.data.mapper.toEntity
import com.marginguard.domain.model.Portfolio
import com.marginguard.domain.model.Position
import com.marginguard.domain.repository.PortfolioRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PortfolioRepositoryImpl @Inject constructor(
    private val portfolioDao: PortfolioDao,
    private val positionDao: PositionDao
) : PortfolioRepository {

    override fun observePositions(): Flow<List<Position>> {
        return positionDao.observePositions().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun observePortfolio(): Flow<Portfolio?> {
        return portfolioDao.observePortfolio().map { entity ->
            entity?.toDomain()
        }
    }

    override suspend fun getPortfolio(): Portfolio? {
        return portfolioDao.getPortfolio()?.toDomain()
    }

    override suspend fun upsertPortfolio(portfolio: Portfolio) {
        portfolioDao.upsert(portfolio.toEntity())
    }

    override suspend fun insertPosition(position: Position) {
        positionDao.insert(position.toEntity())
    }

    override suspend fun updatePosition(position: Position) {
        positionDao.update(position.toEntity())
    }

    override suspend fun deletePosition(positionId: Long) {
        positionDao.deleteById(positionId)
    }

    suspend fun ensureDefaultPortfolio() {
        val existingPortfolio = portfolioDao.getPortfolio()
        if (existingPortfolio == null) {
            portfolioDao.upsert(
                PortfolioEntity(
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