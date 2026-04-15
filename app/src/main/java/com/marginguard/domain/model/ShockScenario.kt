package com.marginguard.domain.model

data class ShockScenario(
    val baseSymbol: String = "BTCUSDT",
    val shockPercent: Double
)
