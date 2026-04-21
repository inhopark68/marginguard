package com.marginguard.presentation.strategy

import com.marginguard.domain.model.MarketType

data class StrategyUiState(
    val strategyId: Long? = null,
    val isLoading: Boolean = false,
    val isSymbolLoading: Boolean = false,
    val marketType: MarketType = MarketType.SPOT,
    val symbol: String = "",
    val symbolQuery: String = "",
    val availableSymbols: List<String> = emptyList(),
    val filteredSymbols: List<String> = emptyList(),
    val triggerType: String = "PRICE_ABOVE",
    val triggerPriceInput: String = "",
    val titleInput: String = "",
    val messageInput: String = "",
    val actionType: String = "ALERT_ONLY",
    val actionPercentInput: String = "",
    val repeatEnabled: Boolean = false,
    val currentPriceText: String = "",
    val isPriceRefreshing: Boolean = false,
    val saveSuccess: Boolean = false,
    val errorMessage: String? = null
)