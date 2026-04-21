package com.marginguard.presentation.history

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun AlertHistoryRoute(
    onNavigateBack: () -> Unit,
    onNavigateHome: () -> Unit,
    viewModel: AlertHistoryViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    AlertHistoryScreen(
        uiState = uiState,
        onEvent = viewModel::onEvent,
        onNavigateBack = onNavigateBack,
        onNavigateHome = onNavigateHome
    )
}