package com.marginguard.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.marginguard.data.local.entity.ScenarioAlertEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ScenarioAlertDao {

    @Query("SELECT * FROM scenario_alerts WHERE isActive = 1 ORDER BY id DESC")
    fun observeActiveAlerts(): Flow<List<ScenarioAlertEntity>>

    @Query("SELECT * FROM scenario_alerts ORDER BY id DESC")
    fun observeAllAlerts(): Flow<List<ScenarioAlertEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(alert: ScenarioAlertEntity): Long

    @Update
    suspend fun update(alert: ScenarioAlertEntity)

    @Delete
    suspend fun delete(alert: ScenarioAlertEntity)

    @Query("UPDATE scenario_alerts SET isActive = :isActive WHERE id = :alertId")
    suspend fun setActive(alertId: Long, isActive: Boolean)

    @Query("SELECT * FROM scenario_alerts WHERE id = :alertId LIMIT 1")
    suspend fun getById(alertId: Long): ScenarioAlertEntity?
}