package com.marginguard.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.marginguard.domain.usecase.CalculateSurvivalScoreUseCase
import com.marginguard.domain.usecase.portfolio.EnsureDefaultPortfolioUseCase
import com.marginguard.domain.usecase.portfolio.ObservePortfolioUseCase
import com.marginguard.domain.usecase.position.ObservePositionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

@HiltViewModel
class MainViewModel @Inject constructor(
    private val ensureDefaultPortfolioUseCase: EnsureDefaultPortfolioUseCase,
    private val observePositionsUseCase: ObservePositionsUseCase,
    private val observePortfolioUseCase: ObservePortfolioUseCase,
    private val calculateSurvivalScoreUseCase: CalculateSurvivalScoreUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState = _uiState.asStateFlow()

    init {
        initializePortfolio()
        observeDashboard()
    }

    private fun initializePortfolio() {
        viewModelScope.launch {
            ensureDefaultPortfolioUseCase()
        }
    }

    private fun observeDashboard() {
        viewModelScope.launch {
            combine(
                observePositionsUseCase(),
                observePortfolioUseCase()
            ) { positions, portfolio ->
                positions to portfolio
            }.collect { (positions, portfolio) ->
                val survival = portfolio?.let {
                    calculateSurvivalScoreUseCase(it, positions)
                }

                _uiState.value = MainUiState(
                    positions = positions,
                    portfolio = portfolio,
                    survivalScore = survival?.score,
                    survivalLevel = survival?.level,
                    survivalBufferPercent = survival?.bufferPercent,
                    survivalMessage = survival?.message
                )
            }
        }
    }
}