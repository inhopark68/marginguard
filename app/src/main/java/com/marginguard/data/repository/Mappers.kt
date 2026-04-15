package com.marginguard.data.repository

import com.marginguard.data.local.entity.AlertHistoryEntity
import com.marginguard.data.local.entity.PortfolioEntity
import com.marginguard.data.local.entity.PositionEntity
import com.marginguard.data.local.entity.ScenarioAlertEntity
import com.marginguard.domain.model.ActionType
import com.marginguard.domain.model.AlertHistory
import com.marginguard.domain.model.AlertTriggerType
import com.marginguard.domain.model.Portfolio
import com.marginguard.domain.model.Position
import com.marginguard.domain.model.PositionSide
import com.marginguard.domain.model.ScenarioAlert

fun PositionEntity.toDomain(): Position = Position(
    id = id,
    symbol = symbol,
    side = PositionSide.valueOf(side),
    entryPrice = entryPrice,
    markPrice = markPrice,
    quantity = quantity,
    leverage = leverage,
    marginUsed = marginUsed,
    takeProfitPrice = takeProfitPrice,
    stopLossPrice = stopLossPrice,
    exchange = exchange
)

fun Position.toEntity(): PositionEntity = PositionEntity(
    id = id,
    symbol = symbol,
    side = side.name,
    entryPrice = entryPrice,
    markPrice = markPrice,
    quantity = quantity,
    leverage = leverage,
    marginUsed = marginUsed,
    takeProfitPrice = takeProfitPrice,
    stopLossPrice = stopLossPrice,
    exchange = exchange
)

fun PortfolioEntity.toDomain(): Portfolio = Portfolio(
    totalAsset = totalAsset,
    availableMargin = availableMargin,
    usedMargin = usedMargin,
    bonusBalance = bonusBalance
)

fun Portfolio.toEntity(): PortfolioEntity = PortfolioEntity(
    totalAsset = totalAsset,
    availableMargin = availableMargin,
    usedMargin = usedMargin,
    bonusBalance = bonusBalance
)

fun ScenarioAlertEntity.toDomain(): ScenarioAlert = ScenarioAlert(
    id = id,
    symbol = symbol,
    triggerType = AlertTriggerType.valueOf(triggerType),
    triggerPrice = triggerPrice,
    title = title,
    message = message,
    actionType = ActionType.valueOf(actionType),
    actionPercent = actionPercent,
    repeatEnabled = repeatEnabled,
    isActive = isActive
)

fun ScenarioAlert.toEntity(): ScenarioAlertEntity = ScenarioAlertEntity(
    id = id,
    symbol = symbol,
    triggerType = triggerType.name,
    triggerPrice = triggerPrice,
    title = title,
    message = message,
    actionType = actionType.name,
    actionPercent = actionPercent,
    repeatEnabled = repeatEnabled,
    isActive = isActive
)

fun AlertHistoryEntity.toDomain(): AlertHistory = AlertHistory(
    id = id,
    scenarioId = scenarioId,
    symbol = symbol,
    triggeredPrice = triggeredPrice,
    triggeredAt = triggeredAt,
    userAction = userAction,
    actionRecordedAt = actionRecordedAt,
    scenarioTitle = scenarioTitle
)

fun AlertHistory.toEntity(): AlertHistoryEntity = AlertHistoryEntity(
    id = id,
    scenarioId = scenarioId,
    symbol = symbol,
    triggeredPrice = triggeredPrice,
    triggeredAt = triggeredAt,
    userAction = userAction,
    actionRecordedAt = actionRecordedAt,
    scenarioTitle = scenarioTitle
)
