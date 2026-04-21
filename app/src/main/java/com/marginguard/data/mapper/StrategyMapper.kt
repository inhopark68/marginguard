package com.marginguard.data.mapper

import com.marginguard.data.local.entity.StrategyEntity
import com.marginguard.domain.model.Strategy

fun StrategyEntity.toDomain(): Strategy {
    return Strategy(
        id = id,
        title = title,
        symbol = symbol,
        triggerType = triggerType,
        triggerPrice = triggerPrice,
        isActive = isActive
    )
}