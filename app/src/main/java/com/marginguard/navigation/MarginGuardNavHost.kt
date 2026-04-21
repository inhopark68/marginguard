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
import com.marginguard.presentation.btcc.BtccRoute
import com.marginguard.presentation.main.MainRoute
import com.marginguard.presentation.positioneditor.PositionEditorRoute
import com.marginguard.presentation.positionlist.PositionListRoute
import com.marginguard.presentation.settings.SettingsRoute
import com.marginguard.presentation.strategy.StrategyRoute
import com.marginguard.presentation.strategylist.StrategyListRoute

@Composable
fun MarginGuardNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    paddingValues: PaddingValues = PaddingValues()
) {
    val navigateHome: () -> Unit = {
        navController.navigate(AppRoute.Main.route) {
            popUpTo(AppRoute.Main.route) {
                inclusive = false
            }
            launchSingleTop = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = AppRoute.Main.route,
        modifier = modifier.padding(paddingValues)
    ) {
        composable(AppRoute.Main.route) {
            MainRoute(navController = navController)
        }

        composable(AppRoute.PositionList.route) { backStackEntry ->
            val savedStateHandle = backStackEntry.savedStateHandle
            val savedIsEditMode = savedStateHandle.get<Boolean>("position_saved")

            PositionListRoute(
                onNavigateBack = { navController.popBackStack() },
                onNavigateHome = navigateHome,
                onNavigateToEditor = { positionId ->
                    navController.navigate(AppRoute.PositionEditor.createRoute(positionId))
                },
                onAddClick = {
                    navController.navigate(AppRoute.PositionEditor.createRoute(null))
                },
                savedResultIsEditMode = savedIsEditMode,
                onSavedResultConsumed = {
                    savedStateHandle.remove<Boolean>("position_saved")
                }
            )
        }

        composable(
            route = AppRoute.PositionEditor.route,
            arguments = listOf(
                navArgument("positionId") {
                    type = NavType.LongType
                    defaultValue = -1L
                }
            )
        ) { backStackEntry ->
            val positionIdArg = backStackEntry.arguments?.getLong("positionId") ?: -1L
            val positionId = positionIdArg.takeIf { it > 0L }

            PositionEditorRoute(
                positionId = positionId,
                onSaved = {
                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("position_saved", positionId != null)
                    navController.popBackStack()
                },
                onNavigateBack = { navController.popBackStack() },
                onNavigateHome = navigateHome
            )
        }

        composable(AppRoute.StrategyList.route) {
            StrategyListRoute(
                onAddClick = {
                    navController.navigate(AppRoute.StrategyEditor.createRoute())
                },
                onItemClick = { alertId ->
                    navController.navigate(AppRoute.StrategyEditor.createRoute(alertId))
                },
                onNavigateBack = { navController.popBackStack() },
                onNavigateHome = navigateHome
            )
        }

        composable(
            route = AppRoute.StrategyEditor.route,
            arguments = listOf(
                navArgument("alertId") {
                    type = NavType.LongType
                    defaultValue = -1L
                }
            )
        ) {
            StrategyRoute()
        }

        composable(AppRoute.Btcc.route) {
            BtccRoute(
                onNavigateBack = { navController.popBackStack() },
                onNavigateHome = navigateHome
            )
        }

        composable(AppRoute.Settings.route) {
            SettingsRoute(
                onNavigateBack = { navController.popBackStack() },
                onNavigateHome = navigateHome,
                onNavigateBtcc = {
                    navController.navigate(AppRoute.Btcc.route)
                }
            )
        }
    }
}