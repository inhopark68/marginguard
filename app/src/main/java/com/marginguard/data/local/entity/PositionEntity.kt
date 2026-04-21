package com.marginguard.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "positions",
    indices = [
        Index(value = ["symbol"]),
        Index(value = ["exchange"]),
        Index(value = ["symbol", "exchange"])
    ]
)
data class PositionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val symbol: String,
    val side: String,
    val entryPrice: Double,
    val markPrice: Double,
    val quantity: Double,
    val leverage: Int,
    val marginUsed: Double,
    val takeProfitPrice: Double?,
    val stopLossPrice: Double?,
    val exchange: String,
    val liquidationPrice: Double? = null
)