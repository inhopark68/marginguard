package com.marginguard.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scenario_alerts")
data class ScenarioAlertEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val symbol: String,
    val triggerType: String,
    val triggerPrice: Double,
    val title: String,
    val message: String,
    val actionType: String,
    val actionPercent: Int?,
    val repeatEnabled: Boolean,
    val isActive: Boolean
)
