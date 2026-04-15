package com.marginguard.presentation.strategy

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun StrategyRoute(
    alertId: Long?,
    onSaved: () -> Unit,
    viewModel: StrategyViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(alertId) {
        viewModel.onEvent(StrategyFormEvent.Initialize(alertId))
    }

    LaunchedEffect(uiState.saveSuccess) {
        if (uiState.saveSuccess) {
            onSaved()
            viewModel.onEvent(StrategyFormEvent.SaveSuccessConsumed)
        }
    }

    StrategyScreen(uiState = uiState, onEvent = viewModel::onEvent)
}
