package com.marginguard.domain.model

data class AlertHistory(
    val id: Long = 0L,
    val scenarioId: Long,
    val symbol: String,
    val triggeredPrice: Double,
    val triggeredAt: Long,
    val userAction: String? = null,
    val actionRecordedAt: Long? = null,
    val scenarioTitle: String? = null
)
