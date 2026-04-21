package com.marginguard.presentation.btcc

data class BtccUiState(
    val price: Double? = null,
    val previousPrice: Double? = null,
    val changePercent: Double? = null,
    val symbol: String = "BTCUSDT",
    val symbols: List<String> = listOf("BTCUSDT", "ETHUSDT", "XRPUSDT"),
    val priceDirection: PriceDirection = PriceDirection.NONE,
    val isLoading: Boolean = false,
    val error: String? = null
)
