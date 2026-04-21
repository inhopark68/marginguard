package com.marginguard.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "scenario_alerts",
    indices = [
        Index(value = ["symbol"]),
        Index(value = ["isActive"]),
        Index(value = ["symbol", "isActive"])
    ]
)
data class ScenarioAlertEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val symbol: String,
    val triggerType: String,
    val triggerPrice: Double,
    val title: String,
    val message: String,
    val actionType: String,
    val actionPercent: Double,
    val repeatEnabled: Boolean,
    val isActive: Boolean
)