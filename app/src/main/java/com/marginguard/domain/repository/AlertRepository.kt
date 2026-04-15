package com.marginguard.domain.repository

import com.marginguard.domain.model.AlertHistory
import com.marginguard.domain.model.ScenarioAlert
import kotlinx.coroutines.flow.Flow

interface AlertRepository {
    fun observeActiveAlerts(): Flow<List<ScenarioAlert>>
    fun observeAllAlerts(): Flow<List<ScenarioAlert>>
    fun observeAlertHistory(): Flow<List<AlertHistory>>

    suspend fun insertAlert(alert: ScenarioAlert): Long
    suspend fun updateAlert(alert: ScenarioAlert)
    suspend fun deleteAlert(alert: ScenarioAlert)
    suspend fun setAlertActive(alertId: Long, isActive: Boolean)
    suspend fun getAlertById(alertId: Long): ScenarioAlert?

    suspend fun insertHistory(history: AlertHistory): Long
    suspend fun getLastHistoryByScenarioId(scenarioId: Long): AlertHistory?
    suspend fun updateLatestHistoryAction(
        scenarioId: Long,
        userAction: String,
        actionRecordedAt: Long = System.currentTimeMillis()
    )
}
