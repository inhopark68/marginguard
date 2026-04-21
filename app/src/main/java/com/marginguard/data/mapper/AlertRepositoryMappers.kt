package com.marginguard.data.mapper

import com.marginguard.data.local.entity.AlertHistoryEntity
import com.marginguard.data.local.entity.PositionEntity
import com.marginguard.data.local.entity.ScenarioAlertEntity
import com.marginguard.domain.model.ActionType
import com.marginguard.domain.model.AlertHistory
import com.marginguard.domain.model.AlertTriggerType
import com.marginguard.domain.model.Position
import com.marginguard.domain.model.ScenarioAlert

private fun String.toAlertTriggerTypeSafe(): AlertTriggerType {
    return runCatching { AlertTriggerType.valueOf(this) }
        .getOrElse {
            when (uppercase()) {
                "CROSS_UP" -> AlertTriggerType.ABOVE
                "CROSS_DOWN" -> AlertTriggerType.BELOW
                else -> AlertTriggerType.ABOVE
            }
        }
}

private fun String.toActionTypeSafe(): ActionType {
    return runCatching { ActionType.valueOf(this) }
        .getOrElse { ActionType.HOLD }
}

fun ScenarioAlert.toScenarioAlertEntity(): ScenarioAlertEntity {
    return ScenarioAlertEntity(
        id = id,
        symbol = symbol,
        triggerType = triggerType.name,
        triggerPrice = triggerPrice,
        title = title,
        message = message,
        actionType = actionType.name,
        actionPercent = actionPercent?.toDouble() ?: 0.0,
        repeatEnabled = repeatEnabled,
        isActive = isActive
    )
}

fun ScenarioAlertEntity.toDomain(): ScenarioAlert {
    return ScenarioAlert(
        id = id,
        symbol = symbol,
        triggerType = triggerType.toAlertTriggerTypeSafe(),
        triggerPrice = triggerPrice,
        title = title,
        message = message,
        actionType = actionType.toActionTypeSafe(),
        actionPercent = actionPercent.toInt(),
        repeatEnabled = repeatEnabled,
        isActive = isActive
    )
}

fun AlertHistory.toAlertHistoryEntity(): AlertHistoryEntity {
    return AlertHistoryEntity(
        id = id,
        symbol = symbol,
        scenarioId = scenarioId,
        triggeredPrice = triggeredPrice,
        triggeredAt = triggeredAt,
        userAction = userAction ?: "",
        actionRecordedAt = actionRecordedAt,
        scenarioTitle = scenarioTitle ?: ""
    )
}

fun AlertHistoryEntity.toDomain(): AlertHistory {
    return AlertHistory(
        id = id,
        scenarioId = scenarioId,
        symbol = symbol,
        triggeredPrice = triggeredPrice,
        triggeredAt = triggeredAt,
        userAction = userAction?.ifBlank { null },
        actionRecordedAt = actionRecordedAt,
        scenarioTitle = scenarioTitle?.ifBlank { null }
    )
}

fun PositionEntity.toDomain(): Position {
    return Position(
        id = id,
        symbol = symbol,
        side = side,
        entryPrice = entryPrice,
        markPrice = markPrice,
        quantity = quantity,
        leverage = leverage.toDouble(),
        marginUsed = marginUsed,
        takeProfitPrice = takeProfitPrice,
        stopLossPrice = stopLossPrice,
        exchange = exchange
    )
}

fun Position.toEntity(): PositionEntity {
    return PositionEntity(
        id = id,
        symbol = symbol,
        side = side,
        entryPrice = entryPrice,
        markPrice = markPrice,
        quantity = quantity,
        leverage = leverage.toInt(),
        marginUsed = marginUsed,
        takeProfitPrice = takeProfitPrice,
        stopLossPrice = stopLossPrice,
        exchange = exchange,
        liquidationPrice = null
    )
}