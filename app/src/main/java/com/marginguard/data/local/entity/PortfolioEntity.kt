package com.marginguard.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "portfolio")
data class PortfolioEntity(
    @PrimaryKey
    val id: Long = 1L,
    val totalAsset: Double,
    val availableMargin: Double,
    val usedMargin: Double,
    val bonusBalance: Double
)