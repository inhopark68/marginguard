package com.marginguard.domain.model

data class Strategy(
    val id: Long,
    val title: String,
    val symbol: String,
    val triggerType: String,
    val triggerPrice: Double,
    val isActive: Boolean
)