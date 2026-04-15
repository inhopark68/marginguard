package com.marginguard.presentation.history

data class AlertHistoryItemUiModel(
    val id: Long,
    val symbol: String,
    val triggeredAtText: String,
    val triggeredPriceText: String,
    val userActionText: String,
    val scenarioLabel: String
)

data class AlertHistoryUiState(
    val items: List<AlertHistoryItemUiModel> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)
