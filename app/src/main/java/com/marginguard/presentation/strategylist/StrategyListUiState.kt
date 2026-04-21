package com.marginguard.presentation.strategylist

data class StrategyListUiState(
    val isLoading: Boolean = false,
    val items: List<StrategyListItemUiModel> = emptyList(),
    val errorMessage: String? = null
)