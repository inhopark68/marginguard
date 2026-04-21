package com.marginguard.data.remote

data class ExchangeInfoResponse(
    val symbols: List<ExchangeSymbolDto>
)

data class ExchangeSymbolDto(
    val symbol: String,
    val status: String
)

data class PriceTickerResponse(
    val symbol: String,
    val price: String
)