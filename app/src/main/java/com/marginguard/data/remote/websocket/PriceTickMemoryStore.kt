package com.marginguard.data.remote.websocket

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PriceTickMemoryStore @Inject constructor() {
    private val previousPriceMap = mutableMapOf<String, Double>()

    fun getPreviousPrice(symbol: String): Double? = previousPriceMap[symbol]

    fun updatePrice(symbol: String, currentPrice: Double) {
        previousPriceMap[symbol] = currentPrice
    }

    fun clear() {
        previousPriceMap.clear()
    }
}
