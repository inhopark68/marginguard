package com.marginguard.domain.model

data class RiskContribution(
    val symbol: String,
    val side: PositionSide,
    val estimatedLoss: Double,
    val contributionPercent: Double,
    val stressMovePercent: Double
)
