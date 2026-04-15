package com.marginguard.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.marginguard.data.local.entity.PositionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PositionDao {
    @Query("SELECT * FROM positions ORDER BY id DESC")
    fun observePositions(): Flow<List<PositionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(position: PositionEntity)

    @Update
    suspend fun update(position: PositionEntity)

    @Query("DELETE FROM positions WHERE id = :positionId")
    suspend fun delete(positionId: Long)

    @Query("UPDATE positions SET markPrice = :markPrice WHERE symbol = :symbol")
    suspend fun updateMarkPrice(symbol: String, markPrice: Double)
}
