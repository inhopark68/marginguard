package com.marginguard.presentation.strategy

import com.marginguard.domain.model.MarketType

sealed interface StrategyFormEvent {
    data class Initialize(val alertId: Long?) : StrategyFormEvent

    data class MarketTypeChanged(val marketType: MarketType) : StrategyFormEvent
    data object LoadSymbols : StrategyFormEvent

    data class SymbolSelected(val symbol: String) : StrategyFormEvent
    data class SymbolChanged(val value: String) : StrategyFormEvent
    data object SymbolSearchCleared : StrategyFormEvent

    data class TriggerTypeChanged(val value: String) : StrategyFormEvent
    data class TriggerPriceChanged(val value: String) : StrategyFormEvent
    data class TitleChanged(val value: String) : StrategyFormEvent
    data class MessageChanged(val value: String) : StrategyFormEvent
    data class ActionTypeChanged(val value: String) : StrategyFormEvent
    data class ActionPercentChanged(val value: String) : StrategyFormEvent
    data class RepeatEnabledChanged(val value: Boolean) : StrategyFormEvent

    data object RefreshCurrentPrice : StrategyFormEvent
    data object SaveClicked : StrategyFormEvent
    data object SaveSuccessConsumed : StrategyFormEvent
}