package com.marginguard.navigation

sealed class AppRoute(val route: String) {
    data object Main : AppRoute("main")

    data object Settings : AppRoute("settings")

    data object PositionList : AppRoute("position_list")

    data object PositionEditor : AppRoute("position_editor/{positionId}") {
        fun createRoute(positionId: Long? = null): String {
            return "position_editor/${positionId ?: -1L}"
        }
    }

    data object StrategyList : AppRoute("strategy_list")

    data object StrategyEditor : AppRoute("strategy_editor/{alertId}") {
        fun createRoute(alertId: Long? = null): String {
            return "strategy_editor/${alertId ?: -1L}"
        }
    }

    data object Btcc : AppRoute("btcc")
}