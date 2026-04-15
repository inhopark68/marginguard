package com.marginguard.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.marginguard.data.local.entity.AlertHistoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AlertHistoryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(history: AlertHistoryEntity): Long

    @Query("SELECT * FROM alert_history ORDER BY triggeredAt DESC")
    fun observeHistory(): Flow<List<AlertHistoryEntity>>

    @Query("SELECT * FROM alert_history WHERE scenarioId = :scenarioId ORDER BY triggeredAt DESC LIMIT 1")
    suspend fun getLastHistoryByScenarioId(scenarioId: Long): AlertHistoryEntity?

    @Query("""
        UPDATE alert_history
        SET userAction = :userAction,
            actionRecordedAt = :actionRecordedAt
        WHERE id = :historyId
    """)
    suspend fun updateUserAction(historyId: Long, userAction: String, actionRecordedAt: Long)

    @Query("SELECT * FROM alert_history WHERE scenarioId = :scenarioId ORDER BY triggeredAt DESC LIMIT 1")
    suspend fun getLatestTriggeredHistory(scenarioId: Long): AlertHistoryEntity?
}
