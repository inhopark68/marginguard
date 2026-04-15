package com.marginguard.presentation.strategylist

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun StrategyListRoute(
    onAddClick: () -> Unit,
    onItemClick: (Long) -> Unit,
    viewModel: StrategyListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    StrategyListScreen(
        uiState = uiState,
        onEvent = viewModel::onEvent,
        onAddClick = onAddClick,
        onItemClick = onItemClick
    )
}
