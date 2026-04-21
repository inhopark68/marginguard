package com.marginguard.presentation.portfolio

data class PortfolioUiState(
    val totalAssetInput: String = "",
    val availableMarginInput: String = "",
    val usedMarginInput: String = "",
    val bonusBalanceInput: String = "",
    val isLoading: Boolean = true,
    val isSaving: Boolean = false,
    val saveSuccess: Boolean = false,
    val errorMessage: String? = null
)
