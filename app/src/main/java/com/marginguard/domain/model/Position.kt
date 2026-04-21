package com.marginguard.domain.model

data class Position(
    val id: Long,
    val symbol: String,
    val side: String,
    val entryPrice: Double,
    val markPrice: Double,
    val quantity: Double,
    val leverage: Double,
    val marginUsed: Double,
    val takeProfitPrice: Double?,
    val stopLossPrice: Double?,
    val exchange: String
)