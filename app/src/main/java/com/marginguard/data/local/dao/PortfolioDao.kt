package com.marginguard.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.marginguard.data.local.entity.PortfolioEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PortfolioDao {
    @Query("SELECT * FROM portfolio WHERE id = 1")
    fun observePortfolio(): Flow<PortfolioEntity?>

    @Query("SELECT * FROM portfolio WHERE id = 1")
    suspend fun getPortfolio(): PortfolioEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(portfolio: PortfolioEntity)
}
