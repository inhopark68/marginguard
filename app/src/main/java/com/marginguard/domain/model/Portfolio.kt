package com.marginguard.domain.model

data class Portfolio(
    val totalAsset: Double = 0.0,
    val availableMargin: Double = 0.0,
    val usedMargin: Double = 0.0,
    val bonusBalance: Double = 0.0
)
