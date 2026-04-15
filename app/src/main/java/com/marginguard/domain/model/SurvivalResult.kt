package com.marginguard.domain.model

data class SurvivalResult(
    val score: Int,
    val level: SurvivalRiskLevel,
    val bufferPercent: Double,
    val message: String
)
