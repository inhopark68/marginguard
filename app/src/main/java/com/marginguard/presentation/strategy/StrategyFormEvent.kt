package com.marginguard.presentation.strategy

import com.marginguard.domain.model.ActionType
import com.marginguard.domain.model.AlertTriggerType

sealed interface StrategyFormEvent {
    data class Initialize(val alertId: Long?) : StrategyFormEvent
    data class SymbolChanged(val value: String) : StrategyFormEvent
    data class TriggerTypeChanged(val value: AlertTriggerType) : StrategyFormEvent
    data class TriggerPriceChanged(val value: String) : StrategyFormEvent
    data class TitleChanged(val value: String) : StrategyFormEvent
    data class MessageChanged(val value: String) : StrategyFormEvent
    data class ActionTypeChanged(val value: ActionType) : StrategyFormEvent
    data class ActionPercentChanged(val value: String) : StrategyFormEvent
    data class RepeatEnabledChanged(val value: Boolean) : StrategyFormEvent
    data object SaveClicked : StrategyFormEvent
    data object SaveSuccessConsumed : StrategyFormEvent
}
