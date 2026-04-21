package com.marginguard.data.local.migration

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

object AppMigrations {

    val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(db: SupportSQLiteDatabase) {
            migratePortfolio(db)
            migratePositions(db)
            createIndexes(db)
        }

        private fun migratePortfolio(db: SupportSQLiteDatabase) {
            db.execSQL("""
                CREATE TABLE IF NOT EXISTS portfolio_new (
                    id INTEGER NOT NULL,
                    totalAsset REAL NOT NULL,
                    availableMargin REAL NOT NULL,
                    usedMargin REAL NOT NULL,
                    bonusBalance REAL NOT NULL,
                    PRIMARY KEY(id)
                )
            """.trimIndent())

            val columns = getTableColumns(db, "portfolio")

            when {
                columns.contains("totalBalance") && columns.contains("availableBalance") -> {
                    db.execSQL("""
                        INSERT INTO portfolio_new (
                            id, totalAsset, availableMargin, usedMargin, bonusBalance
                        )
                        SELECT
                            id,
                            COALESCE(totalBalance, 0.0),
                            COALESCE(availableBalance, 0.0),
                            0.0,
                            0.0
                        FROM portfolio
                    """.trimIndent())
                }

                columns.contains("totalAsset") && columns.contains("availableMargin") -> {
                    val hasUsedMargin = columns.contains("usedMargin")
                    val hasBonusBalance = columns.contains("bonusBalance")

                    db.execSQL("""
                        INSERT INTO portfolio_new (
                            id, totalAsset, availableMargin, usedMargin, bonusBalance
                        )
                        SELECT
                            id,
                            COALESCE(totalAsset, 0.0),
                            COALESCE(availableMargin, 0.0),
                            ${if (hasUsedMargin) "COALESCE(usedMargin, 0.0)" else "0.0"},
                            ${if (hasBonusBalance) "COALESCE(bonusBalance, 0.0)" else "0.0"}
                        FROM portfolio
                    """.trimIndent())
                }

                else -> {
                    db.execSQL("""
                        INSERT INTO portfolio_new (
                            id, totalAsset, availableMargin, usedMargin, bonusBalance
                        )
                        VALUES (1, 0.0, 0.0, 0.0, 0.0)
                    """.trimIndent())
                }
            }

            db.execSQL("DROP TABLE IF EXISTS portfolio")
            db.execSQL("ALTER TABLE portfolio_new RENAME TO portfolio")
        }

        private fun migratePositions(db: SupportSQLiteDatabase) {
            db.execSQL("""
                CREATE TABLE IF NOT EXISTS positions_new (
                    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    symbol TEXT NOT NULL,
                    side TEXT NOT NULL,
                    entryPrice REAL NOT NULL,
                    markPrice REAL NOT NULL,
                    quantity REAL NOT NULL,
                    leverage INTEGER NOT NULL,
                    marginUsed REAL NOT NULL,
                    takeProfitPrice REAL,
                    stopLossPrice REAL,
                    exchange TEXT NOT NULL,
                    liquidationPrice REAL
                )
            """.trimIndent())

            val tables = getAllTables(db)
            if (!tables.contains("positions")) {
                db.execSQL("ALTER TABLE positions_new RENAME TO positions")
                return
            }

            val columns = getTableColumns(db, "positions")

            val idExpr = if (columns.contains("id")) "id" else "NULL"
            val symbolExpr = if (columns.contains("symbol")) "symbol" else "''"
            val sideExpr = if (columns.contains("side")) "side" else "'LONG'"
            val entryPriceExpr = if (columns.contains("entryPrice")) "COALESCE(entryPrice, 0.0)" else "0.0"
            val markPriceExpr = when {
                columns.contains("markPrice") -> "COALESCE(markPrice, 0.0)"
                columns.contains("entryPrice") -> "COALESCE(entryPrice, 0.0)"
                else -> "0.0"
            }
            val quantityExpr = if (columns.contains("quantity")) "COALESCE(quantity, 0.0)" else "0.0"
            val leverageExpr = if (columns.contains("leverage")) "CAST(COALESCE(leverage, 1) AS INTEGER)" else "1"
            val marginUsedExpr = if (columns.contains("marginUsed")) "COALESCE(marginUsed, 0.0)" else "0.0"
            val tpExpr = if (columns.contains("takeProfitPrice")) "takeProfitPrice" else "NULL"
            val slExpr = if (columns.contains("stopLossPrice")) "stopLossPrice" else "NULL"
            val exchangeExpr = if (columns.contains("exchange")) "exchange" else "''"
            val liquidationExpr = if (columns.contains("liquidationPrice")) "liquidationPrice" else "NULL"

            db.execSQL("""
                INSERT INTO positions_new (
                    id, symbol, side, entryPrice, markPrice, quantity, leverage,
                    marginUsed, takeProfitPrice, stopLossPrice, exchange, liquidationPrice
                )
                SELECT
                    $idExpr,
                    $symbolExpr,
                    $sideExpr,
                    $entryPriceExpr,
                    $markPriceExpr,
                    $quantityExpr,
                    $leverageExpr,
                    $marginUsedExpr,
                    $tpExpr,
                    $slExpr,
                    $exchangeExpr,
                    $liquidationExpr
                FROM positions
            """.trimIndent())

            db.execSQL("DROP TABLE IF EXISTS positions")
            db.execSQL("ALTER TABLE positions_new RENAME TO positions")
        }

        private fun createIndexes(db: SupportSQLiteDatabase) {
            db.execSQL("CREATE INDEX IF NOT EXISTS index_alert_history_scenarioId ON alert_history(scenarioId)")
            db.execSQL("CREATE INDEX IF NOT EXISTS index_alert_history_symbol ON alert_history(symbol)")
            db.execSQL("CREATE INDEX IF NOT EXISTS index_alert_history_triggeredAt ON alert_history(triggeredAt)")

            db.execSQL("CREATE INDEX IF NOT EXISTS index_positions_symbol ON positions(symbol)")
            db.execSQL("CREATE INDEX IF NOT EXISTS index_positions_exchange ON positions(exchange)")
            db.execSQL("CREATE INDEX IF NOT EXISTS index_positions_symbol_exchange ON positions(symbol, exchange)")

            db.execSQL("CREATE INDEX IF NOT EXISTS index_scenario_alerts_symbol ON scenario_alerts(symbol)")
            db.execSQL("CREATE INDEX IF NOT EXISTS index_scenario_alerts_isActive ON scenario_alerts(isActive)")
            db.execSQL("CREATE INDEX IF NOT EXISTS index_scenario_alerts_symbol_isActive ON scenario_alerts(symbol, isActive)")

            db.execSQL("CREATE INDEX IF NOT EXISTS index_strategies_symbol ON strategies(symbol)")
            db.execSQL("CREATE INDEX IF NOT EXISTS index_strategies_isActive ON strategies(isActive)")
            db.execSQL("CREATE INDEX IF NOT EXISTS index_strategies_symbol_isActive ON strategies(symbol, isActive)")
        }

        private fun getTableColumns(db: SupportSQLiteDatabase, tableName: String): Set<String> {
            val columns = mutableSetOf<String>()
            db.query("PRAGMA table_info($tableName)").use { cursor ->
                val nameIndex = cursor.getColumnIndex("name")
                while (cursor.moveToNext()) {
                    columns.add(cursor.getString(nameIndex))
                }
            }
            return columns
        }

        private fun getAllTables(db: SupportSQLiteDatabase): Set<String> {
            val tables = mutableSetOf<String>()
            db.query("SELECT name FROM sqlite_master WHERE type='table'").use { cursor ->
                val nameIndex = cursor.getColumnIndex("name")
                while (cursor.moveToNext()) {
                    tables.add(cursor.getString(nameIndex))
                }
            }
            return tables
        }
    }
}