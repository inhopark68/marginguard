package com.marginguard.domain.model

data class PriceTick(
    val symbol: String,
    val price: Double,
    val timestamp: Long = System.currentTimeMillis()
)