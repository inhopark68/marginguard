package com.marginguard.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

data class BinancePriceResponse(
    val symbol: String,
    val price: String
)

data class BinanceExchangeInfoResponse(
    val symbols: List<BinanceSymbolDto>
)

data class BinanceSymbolDto(
    val symbol: String,
    val status: String,
    val quoteAsset: String
)

interface BinanceApi {

    @GET("api/v3/ticker/price")
    suspend fun getCurrentPrice(
        @Query("symbol") symbol: String
    ): BinancePriceResponse

    @GET("api/v3/exchangeInfo")
    suspend fun getExchangeInfo(): BinanceExchangeInfoResponse
}