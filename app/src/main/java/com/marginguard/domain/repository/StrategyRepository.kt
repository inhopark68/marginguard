package com.marginguard.domain.repository

import com.marginguard.domain.model.Strategy
import com.marginguard.presentation.strategy.StrategyUiState
import kotlinx.coroutines.flow.Flow

interface StrategyRepository {
    suspend fun getStrategy(alertId: Long): StrategyUiState?
    suspend fun saveStrategy(state: StrategyUiState)
    fun observeStrategies(): Flow<List<Strategy>>
}