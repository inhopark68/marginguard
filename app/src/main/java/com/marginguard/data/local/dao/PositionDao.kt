package com.marginguard.data.local.dao

import androidx.room.*
import com.marginguard.data.local.entity.PositionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PositionDao {

    @Query("SELECT * FROM positions")
    fun observePositions(): Flow<List<PositionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(position: PositionEntity)

    @Update
    suspend fun update(position: PositionEntity)

    @Query("DELETE FROM positions WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("""
    UPDATE positions 
    SET markPrice = :markPrice 
    WHERE symbol = :symbol
""")
    suspend fun updateMarkPrice(symbol: String, markPrice: Double)
}