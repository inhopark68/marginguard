package com.marginguard.domain.model

data class Position(
    val id: Long = 0L,
    val symbol: String,
    val side: PositionSide,
    val entryPrice: Double,
    val markPrice: Double,
    val quantity: Double,
    val leverage: Int,
    val marginUsed: Double,
    val takeProfitPrice: Double? = null,
    val stopLossPrice: Double? = null,
    val exchange: String
)
