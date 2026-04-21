package com.marginguard.presentation.portfolio

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun PortfolioRoute(
    onSaved: () -> Unit,
    onNavigateBack: () -> Unit,
    onNavigateHome: () -> Unit,
    viewModel: PortfolioViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.onEvent(PortfolioEvent.Initialize)
    }

    LaunchedEffect(uiState.saveSuccess) {
        if (uiState.saveSuccess) {
            onSaved()
            viewModel.onEvent(PortfolioEvent.SaveSuccessConsumed)
        }
    }

    PortfolioScreen(
        uiState = uiState,
        onEvent = viewModel::onEvent,
        onNavigateBack = onNavigateBack,
        onNavigateHome = onNavigateHome
    )
}