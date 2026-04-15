package com.marginguard.navigation

sealed class AppRoute(val route: String) {
    data object Main : AppRoute("main")
    data object StrategyList : AppRoute("strategy_list")
    data object AlertHistory : AppRoute("alert_history")
    data object Settings : AppRoute("settings")
    data object StrategyEditor : AppRoute("strategy_editor?alertId={alertId}") {
        fun createRoute(alertId: Long? = null): String =
            if (alertId == null) "strategy_editor?alertId=-1" else "strategy_editor?alertId=$alertId"
    }
}
