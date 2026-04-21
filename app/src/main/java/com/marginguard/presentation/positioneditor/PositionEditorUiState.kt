package com.marginguard.presentation.positioneditor

enum class QuantityInputType {
    USDT, BTC, KRW
}

data class PositionEditorUiState(
    val symbol: String = "",
    val entryPrice: String = "",
    val quantityInput: String = "",
    val quantityInputType: QuantityInputType = QuantityInputType.USDT,
    val side: String = "LONG",
    val leverage: String = "1",
    val takeProfitPrice: String = "",
    val stopLossPrice: String = "",
    val exchange: String = "BINANCE",
    val markPrice: String = "",
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val isMarkPriceLoading: Boolean = false,
    val errorMessage: String? = null,
    val symbolQuery: String = "",
    val availableSymbols: List<String> = emptyList(),
    val filteredSymbols: List<String> = emptyList(),
    val isSymbolLoading: Boolean = false
)