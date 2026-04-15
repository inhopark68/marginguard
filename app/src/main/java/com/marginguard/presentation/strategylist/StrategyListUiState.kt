package com.marginguard.presentation.strategylist

data class StrategyListItemUiModel(
    val id: Long,
    val symbol: String,
    val triggerSummary: String,
    val actionSummary: String,
    val repeatSummary: String,
    val isActive: Boolean
)

data class StrategyListUiState(
    val items: List<StrategyListItemUiModel> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)
