package com.marginguard.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.marginguard.presentation.history.AlertHistoryRoute
import com.marginguard.presentation.main.MainRoute
import com.marginguard.presentation.settings.SettingsScreen
import com.marginguard.presentation.strategy.StrategyRoute
import com.marginguard.presentation.strategylist.StrategyListRoute

@Composable
fun MarginGuardNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    paddingValues: PaddingValues = PaddingValues()
) {
    NavHost(
        navController = navController,
        startDestination = AppRoute.Main.route,
        modifier = modifier.padding(paddingValues)
    ) {
        composable(AppRoute.Main.route) {
            MainRoute(navController = navController)
        }
        composable(AppRoute.StrategyList.route) {
            StrategyListRoute(
                onAddClick = { navController.navigate(AppRoute.StrategyEditor.createRoute()) },
                onItemClick = { alertId -> navController.navigate(AppRoute.StrategyEditor.createRoute(alertId)) }
            )
        }
        composable(AppRoute.AlertHistory.route) {
            AlertHistoryRoute()
        }
        composable(AppRoute.Settings.route) {
            SettingsScreen()
        }
        composable(
            route = AppRoute.StrategyEditor.route,
            arguments = listOf(navArgument("alertId") {
                type = NavType.LongType
                defaultValue = -1L
            })
        ) { backStackEntry ->
            val alertIdArg = backStackEntry.arguments?.getLong("alertId") ?: -1L
            val alertId = alertIdArg.takeIf { it > 0L }
            StrategyRoute(
                alertId = alertId,
                onSaved = { navController.popBackStack() }
            )
        }
    }
}
