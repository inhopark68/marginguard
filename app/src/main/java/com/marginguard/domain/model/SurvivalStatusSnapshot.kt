package com.marginguard.domain.model

data class SurvivalStatusSnapshot(
    val score: Int,
    val level: SurvivalRiskLevel,
    val bufferPercent: Double,
    val checkedAt: Long = System.currentTimeMillis()
)
