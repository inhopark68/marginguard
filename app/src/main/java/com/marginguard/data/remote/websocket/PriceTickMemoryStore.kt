package com.marginguard.data.remote.websocket

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PriceTickMemoryStore @Inject constructor() {
    private val priceMap = mutableMapOf<String, Double>()

    fun getPreviousPrice(symbol: String): Double? {
        return priceMap[symbol.trim().uppercase()]
    }

    fun updatePrice(symbol: String, price: Double) {
        priceMap[symbol.trim().uppercase()] = price
    }

    fun clear() {
        priceMap.clear()
    }
}