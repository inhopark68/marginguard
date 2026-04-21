package com.marginguard.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "strategies",
    indices = [
        Index(value = ["symbol"]),
        Index(value = ["isActive"]),
        Index(value = ["symbol", "isActive"])
    ]
)
data class StrategyEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val title: String,
    val symbol: String,
    val triggerType: String,
    val triggerPrice: Double,
    val isActive: Boolean
)