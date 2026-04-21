package com.marginguard.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.marginguard.data.local.entity.AlertHistoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AlertHistoryDao {

    @Query("SELECT * FROM alert_history ORDER BY triggeredAt DESC")
    fun observeHistory(): Flow<List<AlertHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(history: AlertHistoryEntity): Long

    @Query("""
        SELECT * FROM alert_history
        WHERE scenarioId = :scenarioId
        ORDER BY triggeredAt DESC
        LIMIT 1
    """)
    suspend fun getLastByScenarioId(scenarioId: Long): AlertHistoryEntity?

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
    suspend fun updateLatestAction(
        scenarioId: Long,
        userAction: String,
        actionRecordedAt: Long
    )
}