package com.marginguard.presentation.strategylist

sealed interface StrategyListEvent {
    data class ToggleActive(val id: Long, val isActive: Boolean) : StrategyListEvent
    data class DeleteClicked(val id: Long) : StrategyListEvent
    data object ErrorMessageConsumed : StrategyListEvent
}
