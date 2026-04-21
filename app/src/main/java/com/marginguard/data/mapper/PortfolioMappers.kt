package com.marginguard.data.mapper

import com.marginguard.data.local.entity.PortfolioEntity
import com.marginguard.domain.model.Portfolio

fun PortfolioEntity.toDomain(): Portfolio {
    return Portfolio(
        id = id,
        totalAsset = totalAsset,
        availableMargin = availableMargin,
        usedMargin = usedMargin,
        bonusBalance = bonusBalance
    )
}

fun Portfolio.toEntity(): PortfolioEntity {
    return PortfolioEntity(
        id = id,
        totalAsset = totalAsset,
        availableMargin = availableMargin,
        usedMargin = usedMargin,
        bonusBalance = bonusBalance
    )
}