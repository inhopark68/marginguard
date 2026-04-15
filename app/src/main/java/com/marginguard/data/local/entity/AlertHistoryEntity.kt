package com.marginguard.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "alert_history")
data class AlertHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val scenarioId: Long,
    val symbol: String,
    val triggeredPrice: Double,
    val triggeredAt: Long,
    val userAction: String?,
    val actionRecordedAt: Long?,
    val scenarioTitle: String?
)
