package com.marginguard.domain.repository

import com.marginguard.data.remote.BinanceApi
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MarketRepository @Inject constructor(
    private val binanceApi: BinanceApi
) {

    suspend fun getSymbols(): List<String> {
        return try {
            binanceApi.getExchangeInfo()
                .symbols
                .asSequence()
                .filter { it.status == "TRADING" }
                .filter { it.quoteAsset == "USDT" }
                .map { it.symbol }
                .sorted()
                .toList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getCurrentPrice(symbol: String): String {
        return try {
            val normalized = symbol
                .uppercase()
                .replace("/", "")
                .trim()

            binanceApi.getCurrentPrice(normalized).price
        } catch (e: Exception) {
            "0"
        }
    }
}