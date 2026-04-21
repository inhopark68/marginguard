package com.marginguard.presentation.portfolio

sealed interface PortfolioEvent {
    data object Initialize : PortfolioEvent
    data class TotalAssetChanged(val value: String) : PortfolioEvent
    data class AvailableMarginChanged(val value: String) : PortfolioEvent
    data class UsedMarginChanged(val value: String) : PortfolioEvent
    data class BonusBalanceChanged(val value: String) : PortfolioEvent
    data object SaveClicked : PortfolioEvent
    data object SaveSuccessConsumed : PortfolioEvent
    data object ErrorMessageShown : PortfolioEvent
}
