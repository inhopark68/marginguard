package com.marginguard.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "alert_history",
    indices = [
        Index(value = ["scenarioId"]),
        Index(value = ["symbol"]),
        Index(value = ["triggeredAt"])
    ]
)
data class AlertHistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val scenarioId: Long,
    val symbol: String,
    val triggeredPrice: Double,
    val triggeredAt: Long,
    val userAction: String? = null,
    val actionRecordedAt: Long? = null,
    val scenarioTitle: String? = null
)