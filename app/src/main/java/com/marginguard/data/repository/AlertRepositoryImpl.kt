package com.marginguard.data.repository

import com.marginguard.data.local.dao.AlertHistoryDao
import com.marginguard.data.local.dao.ScenarioAlertDao
import com.marginguard.domain.model.AlertHistory
import com.marginguard.domain.model.ScenarioAlert
import com.marginguard.domain.repository.AlertRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AlertRepositoryImpl @Inject constructor(
    private val scenarioAlertDao: ScenarioAlertDao,
    private val alertHistoryDao: AlertHistoryDao
) : AlertRepository {

    override fun observeActiveAlerts(): Flow<List<ScenarioAlert>> =
        scenarioAlertDao.observeActiveAlerts().map { list -> list.map { it.toDomain() } }

    override fun observeAllAlerts(): Flow<List<ScenarioAlert>> =
        scenarioAlertDao.observeAllAlerts().map { list -> list.map { it.toDomain() } }

    override fun observeAlertHistory(): Flow<List<AlertHistory>> =
        alertHistoryDao.observeHistory().map { list -> list.map { it.toDomain() } }

    override suspend fun insertAlert(alert: ScenarioAlert): Long = scenarioAlertDao.insert(alert.toEntity())

    override suspend fun updateAlert(alert: ScenarioAlert) {
        scenarioAlertDao.update(alert.toEntity())
    }

    override suspend fun deleteAlert(alert: ScenarioAlert) {
        scenarioAlertDao.delete(alert.toEntity())
    }

    override suspend fun setAlertActive(alertId: Long, isActive: Boolean) {
        scenarioAlertDao.updateActive(alertId, isActive)
    }

    override suspend fun getAlertById(alertId: Long): ScenarioAlert? =
        scenarioAlertDao.getById(alertId)?.toDomain()

    override suspend fun insertHistory(history: AlertHistory): Long =
        alertHistoryDao.insert(history.toEntity())

    override suspend fun getLastHistoryByScenarioId(scenarioId: Long): AlertHistory? =
        alertHistoryDao.getLastHistoryByScenarioId(scenarioId)?.toDomain()

    override suspend fun updateLatestHistoryAction(
        scenarioId: Long,
        userAction: String,
        actionRecordedAt: Long
    ) {
        val latest = alertHistoryDao.getLatestTriggeredHistory(scenarioId) ?: return
        alertHistoryDao.updateUserAction(
            historyId = latest.id,
            userAction = userAction,
            actionRecordedAt = actionRecordedAt
        )
    }
}
