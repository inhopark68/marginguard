package com.marginguard.domain.model

data class Portfolio(
    val id: Long = 0L,
    val totalAsset: Double,
    val availableMargin: Double,
    val usedMargin: Double,
    val bonusBalance: Double
)