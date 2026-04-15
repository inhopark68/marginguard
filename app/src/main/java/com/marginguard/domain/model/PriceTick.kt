package com.marginguard.domain.model

data class PriceTick(
    val symbol: String,
    val previousPrice: Double?,
    val currentPrice: Double,
    val eventTime: Long = System.currentTimeMillis()
)
