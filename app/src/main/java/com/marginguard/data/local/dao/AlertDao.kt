package com.marginguard.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.marginguard.data.local.entity.AlertHistoryEntity
import com.marginguard.data.local.entity.ScenarioAlertEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AlertDao {

    @Query("SELECT * FROM scenario_alerts WHERE isActive = 1")
    fun observeActiveAlerts(): Flow<List<ScenarioAlertEntity>>

    @Query("SELECT * FROM scenario_alerts ORDER BY id DESC")
    fun observeAllAlerts(): Flow<List<ScenarioAlertEntity>>

    @Query("SELECT * FROM alert_history ORDER BY triggeredAt DESC")
    fun observeAlertHistory(): Flow<List<AlertHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlert(alert: ScenarioAlertEntity): Long

    @Update
    suspend fun updateAlert(alert: ScenarioAlertEntity)

    @Query("DELETE FROM scenario_alerts WHERE id = :alertId")
    suspend fun deleteAlertById(alertId: Long)

    @Query("UPDATE scenario_alerts SET isActive = :isActive WHERE id = :alertId")
    suspend fun setAlertActive(alertId: Long, isActive: Boolean)

    @Query("SELECT * FROM scenario_alerts WHERE id = :alertId LIMIT 1")
    suspend fun getAlertById(alertId: Long): ScenarioAlertEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(history: AlertHistoryEntity): Long

    @Query("""
        SELECT * FROM alert_history
        WHERE scenarioId = :scenarioId
        ORDER BY triggeredAt DESC
        LIMIT 1
    """)
    suspend fun getLastHistoryByScenarioId(scenarioId: Long): AlertHistoryEntity?

    @Query("""
        UPDATE alert_history
        SET userAction = :userAction,
            actionRecordedAt = :actionRecordedAt
        WHERE id = (
            SELECT id FROM alert_history
            WHERE scenarioId = :scenarioId
            ORDER BY triggeredAt DESC
            LIMIT 1
        )
    """)
    suspend fun updateLatestHistoryAction(
        scenarioId: Long,
        userAction: String,
        actionRecordedAt: Long
    )
}