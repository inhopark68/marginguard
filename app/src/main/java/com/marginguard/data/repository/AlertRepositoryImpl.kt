package com.marginguard.data.repository

import com.marginguard.data.local.dao.AlertHistoryDao
import com.marginguard.data.local.dao.ScenarioAlertDao
import com.marginguard.data.mapper.toAlertHistoryEntity
import com.marginguard.data.mapper.toDomain
import com.marginguard.data.mapper.toScenarioAlertEntity
import com.marginguard.domain.model.AlertHistory
import com.marginguard.domain.model.ScenarioAlert
import com.marginguard.domain.repository.AlertRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AlertRepositoryImpl @Inject constructor(
    private val scenarioAlertDao: ScenarioAlertDao,
    private val alertHistoryDao: AlertHistoryDao
) : AlertRepository {

    override fun observeActiveAlerts(): Flow<List<ScenarioAlert>> {
        return scenarioAlertDao.observeActiveAlerts()
            .map { list -> list.map { it.toDomain() } }
    }

    override fun observeAllAlerts(): Flow<List<ScenarioAlert>> {
        return scenarioAlertDao.observeAllAlerts()
            .map { list -> list.map { it.toDomain() } }
    }

    override fun observeAlertHistory(): Flow<List<AlertHistory>> {
        return alertHistoryDao.observeHistory()
            .map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertAlert(alert: ScenarioAlert): Long {
        return scenarioAlertDao.insert(alert.toScenarioAlertEntity())
    }

    override suspend fun updateAlert(alert: ScenarioAlert) {
        scenarioAlertDao.update(alert.toScenarioAlertEntity())
    }

    override suspend fun deleteAlert(alert: ScenarioAlert) {
        scenarioAlertDao.delete(alert.toScenarioAlertEntity())
    }

    override suspend fun setAlertActive(alertId: Long, isActive: Boolean) {
        scenarioAlertDao.setActive(alertId, isActive)
    }

    override suspend fun getAlertById(alertId: Long): ScenarioAlert? {
        return scenarioAlertDao.getById(alertId)?.toDomain()
    }

    override suspend fun insertHistory(history: AlertHistory): Long {
        return alertHistoryDao.insert(history.toAlertHistoryEntity())
    }

    override suspend fun getLastHistoryByScenarioId(scenarioId: Long): AlertHistory? {
        return alertHistoryDao.getLastByScenarioId(scenarioId)?.toDomain()
    }

    override suspend fun updateLatestHistoryAction(
        scenarioId: Long,
        userAction: String,
        actionRecordedAt: Long
    ) {
        alertHistoryDao.updateLatestAction(
            scenarioId = scenarioId,
            userAction = userAction,
            actionRecordedAt = actionRecordedAt
        )
    }
}