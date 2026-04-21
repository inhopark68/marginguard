package com.marginguard.data.repository

import com.marginguard.data.local.dao.StrategyDao
import com.marginguard.data.local.entity.StrategyEntity
import com.marginguard.data.mapper.toDomain
import com.marginguard.domain.model.Strategy
import com.marginguard.domain.repository.StrategyRepository
import com.marginguard.presentation.strategy.StrategyUiState
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class StrategyRepositoryImpl @Inject constructor(
    private val strategyDao: StrategyDao
) : StrategyRepository {

    override suspend fun getStrategy(alertId: Long): StrategyUiState? {
        val entity = strategyDao.getStrategyById(alertId) ?: return null

        return StrategyUiState(
            strategyId = entity.id,
            symbol = entity.symbol,
            triggerType = entity.triggerType,
            triggerPriceInput = entity.triggerPrice.toString(),
            titleInput = entity.title
        )
    }

    override suspend fun saveStrategy(state: StrategyUiState) {
        strategyDao.insertStrategy(
            StrategyEntity(
                id = state.strategyId ?: 0L,
                title = state.titleInput,
                symbol = state.symbol,
                triggerType = state.triggerType,
                triggerPrice = state.triggerPriceInput.toDoubleOrNull() ?: 0.0,
                isActive = true
            )
        )
    }

    override fun observeStrategies(): Flow<List<Strategy>> {
        return strategyDao.observeStrategies().map { entities ->
            entities.map { it.toDomain() }
        }
    }
}