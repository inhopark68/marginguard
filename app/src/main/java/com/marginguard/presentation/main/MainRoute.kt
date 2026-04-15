package com.marginguard.presentation.main

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.marginguard.navigation.AppRoute

@Composable
fun MainRoute(
    navController: NavController,
    viewModel: MainViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    MainScreen(
        uiState = uiState,
        onNavigateToStrategy = { navController.navigate(AppRoute.StrategyList.route) },
        onNavigateToHistory = { navController.navigate(AppRoute.AlertHistory.route) }
    )
}
