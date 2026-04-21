package com.marginguard.core.event

sealed class AppEvent {
    data class MarketPriceUpdated(
        val symbol: String,
        val price: Double
    ) : AppEvent()

    data class AlertTriggered(
        val alertId: Long,
        val symbol: String
    ) : AppEvent()
}