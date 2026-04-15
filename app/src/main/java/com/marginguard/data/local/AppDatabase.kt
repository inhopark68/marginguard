package com.marginguard.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.marginguard.data.local.dao.AlertHistoryDao
import com.marginguard.data.local.dao.PortfolioDao
import com.marginguard.data.local.dao.PositionDao
import com.marginguard.data.local.dao.ScenarioAlertDao
import com.marginguard.data.local.entity.AlertHistoryEntity
import com.marginguard.data.local.entity.PortfolioEntity
import com.marginguard.data.local.entity.PositionEntity
import com.marginguard.data.local.entity.ScenarioAlertEntity

@Database(
    entities = [
        PositionEntity::class,
        PortfolioEntity::class,
        ScenarioAlertEntity::class,
        AlertHistoryEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun positionDao(): PositionDao
    abstract fun portfolioDao(): PortfolioDao
    abstract fun scenarioAlertDao(): ScenarioAlertDao
    abstract fun alertHistoryDao(): AlertHistoryDao
}
