package com.marginguard.data.repository

import com.marginguard.data.local.dao.PositionDao
import com.marginguard.data.remote.websocket.PriceWebSocketClient
import com.marginguard.domain.model.PriceTick
import com.marginguard.domain.repository.PriceRepository
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

@Singleton
class PriceRepositoryImpl @Inject constructor(
    private val positionDao: PositionDao,
    private val priceWebSocketClient: PriceWebSocketClient
) : PriceRepository {

    private val ticks = MutableSharedFlow<PriceTick>(extraBufferCapacity = 64)
    private var currentSymbols: List<String> = emptyList()

    override suspend fun updateMarkPrice(symbol: String, markPrice: Double) {
        positionDao.updateMarkPrice(
            symbol = symbol,
            markPrice = markPrice
        )
    }

    override fun startPriceStream(symbols: List<String>) {
        val normalized = symbols
            .map { it.trim().uppercase() }
            .filter { it.isNotBlank() }
            .distinct()
            .sorted()

        if (normalized == currentSymbols) return
        currentSymbols = normalized

        if (normalized.isEmpty()) {
            stop()
            return
        }

        priceWebSocketClient.connect(normalized) { tick ->
            ticks.tryEmit(tick)
        }
    }

    override fun stop() {
        currentSymbols = emptyList()
        priceWebSocketClient.disconnect()
    }

    override fun observePriceTicks(): Flow<PriceTick> {
        return ticks.asSharedFlow()
    }
}