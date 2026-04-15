package com.marginguard.presentation.strategy

import com.marginguard.domain.model.ActionType
import com.marginguard.domain.model.AlertTriggerType
import com.marginguard.domain.model.ScenarioAlert

fun AlertTriggerType.toDisplayText(): String = when (this) {
    AlertTriggerType.ABOVE -> "이상 상승 시"
    AlertTriggerType.BELOW -> "이하 하락 시"
}

fun ActionType.toDisplayText(): String = when (this) {
    ActionType.TAKE_PROFIT -> "익절"
    ActionType.REDUCE_POSITION -> "비중 축소"
    ActionType.SET_BREAKEVEN_SL -> "본절 SL"
    ActionType.CLOSE_POSITION -> "전량 정리"
    ActionType.HOLD -> "유지"
}

fun ScenarioAlert.toUiState(): StrategyUiState = StrategyUiState(
    alertId = id,
    isEditMode = true,
    isActive = isActive,
    symbol = symbol,
    triggerType = triggerType,
    triggerPriceInput = triggerPrice.toString(),
    titleInput = title,
    messageInput = message,
    actionType = actionType,
    actionPercentInput = actionPercent?.toString().orEmpty(),
    repeatEnabled = repeatEnabled
)
