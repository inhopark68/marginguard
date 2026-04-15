package com.marginguard.presentation.strategylist

import com.marginguard.domain.model.ActionType
import com.marginguard.domain.model.AlertTriggerType
import com.marginguard.domain.model.ScenarioAlert

fun ScenarioAlert.toListItemUiModel(): StrategyListItemUiModel {
    val triggerSummary = when (triggerType) {
        AlertTriggerType.ABOVE -> "이상 상승 시 ${"%.2f".format(triggerPrice)}"
        AlertTriggerType.BELOW -> "이하 하락 시 ${"%.2f".format(triggerPrice)}"
    }

    val actionSummary = when (actionType) {
        ActionType.TAKE_PROFIT -> "익절 ${actionPercent ?: 0}%"
        ActionType.REDUCE_POSITION -> "비중 축소 ${actionPercent ?: 0}%"
        ActionType.SET_BREAKEVEN_SL -> "본절 SL"
        ActionType.CLOSE_POSITION -> "전량 정리"
        ActionType.HOLD -> "유지"
    }

    val repeatSummary = if (repeatEnabled) "반복 알림 켜짐" else "1회 알림"

    return StrategyListItemUiModel(
        id = id,
        symbol = symbol,
        triggerSummary = triggerSummary,
        actionSummary = actionSummary,
        repeatSummary = repeatSummary,
        isActive = isActive
    )
}
