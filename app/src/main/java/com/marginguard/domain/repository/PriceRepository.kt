package com.marginguard.domain.repository

import com.marginguard.domain.model.PriceTick
import kotlinx.coroutines.flow.Flow

interface PriceRepository {
    suspend fun updateMarkPrice(symbol: String, markPrice: Double)
    fun startPriceStream(symbols: List<String>)
    fun stop()
    fun observePriceTicks(): Flow<PriceTick>
}