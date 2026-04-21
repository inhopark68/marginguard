package com.marginguard.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.marginguard.data.local.dao.AlertHistoryDao
import com.marginguard.data.local.dao.PortfolioDao
import com.marginguard.data.local.dao.PositionDao
import com.marginguard.data.local.dao.ScenarioAlertDao
import com.marginguard.data.local.dao.StrategyDao
import com.marginguard.data.local.entity.AlertHistoryEntity
import com.marginguard.data.local.entity.PortfolioEntity
import com.marginguard.data.local.entity.PositionEntity
import com.marginguard.data.local.entity.ScenarioAlertEntity
import com.marginguard.data.local.entity.StrategyEntity

@Database(
    entities = [
        StrategyEntity::class,
        AlertHistoryEntity::class,
        PortfolioEntity::class,
        PositionEntity::class,
        ScenarioAlertEntity::class
    ],
    version = 2,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun strategyDao(): StrategyDao
    abstract fun alertHistoryDao(): AlertHistoryDao
    abstract fun portfolioDao(): PortfolioDao
    abstract fun positionDao(): PositionDao
    abstract fun scenarioAlertDao(): ScenarioAlertDao
}