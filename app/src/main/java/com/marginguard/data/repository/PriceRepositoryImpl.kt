package com.marginguard.data.repository

import com.marginguard.data.local.dao.PositionDao
import com.marginguard.data.remote.websocket.PriceWebSocketClient
import com.marginguard.domain.engine.ScenarioAlertEngine
import com.marginguard.domain.repository.PriceRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PriceRepositoryImpl @Inject constructor(
    private val webSocketClient: PriceWebSocketClient,
    private val positionDao: PositionDao,
    private val scenarioAlertEngine: ScenarioAlertEngine
) : PriceRepository {

    private val scope = CoroutineScope(Dispatchers.IO)
    private var currentSymbols: List<String> = emptyList()

    override fun startPriceStream(symbols: List<String>) {
        val normalized = symbols.distinct().sorted()
        if (normalized == currentSymbols) return

        currentSymbols = normalized
        webSocketClient.disconnect()

        if (normalized.isEmpty()) return

        webSocketClient.connect(normalized) { tick ->
            scope.launch {
                positionDao.updateMarkPrice(tick.symbol, tick.currentPrice)
                scenarioAlertEngine.onPriceUpdate(tick)
            }
        }
    }

    override fun stop() {
        currentSymbols = emptyList()
        webSocketClient.disconnect()
    }
}
