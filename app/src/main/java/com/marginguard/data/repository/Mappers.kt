package com.marginguard.data.repository

import com.marginguard.data.local.entity.PositionEntity
import com.marginguard.domain.model.Position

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
        exchange = exchange
    )
}