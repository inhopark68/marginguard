package com.marginguard.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.marginguard.domain.engine.SurvivalRiskAlertEngine
import com.marginguard.domain.repository.AlertRepository
import com.marginguard.domain.repository.PortfolioRepository
import com.marginguard.domain.repository.PriceRepository
import com.marginguard.domain.usecase.CalculateAvailableMarginUseCase
import com.marginguard.domain.usecase.CalculatePnlUseCase
import com.marginguard.domain.usecase.CalculateSurvivalScoreUseCase
import com.marginguard.presentation.history.toUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

@HiltViewModel
class MainViewModel @Inject constructor(
    private val portfolioRepository: PortfolioRepository,
    private val alertRepository: AlertRepository,
    private val priceRepository: PriceRepository,
    private val calculateAvailableMarginUseCase: CalculateAvailableMarginUseCase,
    private val calculatePnlUseCase: CalculatePnlUseCase,
    private val calculateSurvivalScoreUseCase: CalculateSurvivalScoreUseCase,
    private val survivalRiskAlertEngine: SurvivalRiskAlertEngine
) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        observeDashboard()
        observeSymbolsForStreaming()
    }

    private fun observeDashboard() {
        viewModelScope.launch {
            combine(
                portfolioRepository.observePortfolio(),
                portfolioRepository.observePositions(),
                alertRepository.observeAllAlerts(),
                alertRepository.observeAlertHistory()
            ) { portfolio, positions, alerts, history ->
                survivalRiskAlertEngine.evaluate(portfolio, positions)
                val availableMargin = calculateAvailableMarginUseCase(portfolio, positions)
                val survival = calculateSurvivalScoreUseCase(portfolio, positions)

                MainUiState(
                    availableMarginText = "%.2f USDT".format(availableMargin),
                    totalAssetText = "%.2f USDT".format(portfolio.totalAsset),
                    usedMarginText = "%.2f USDT".format(portfolio.usedMargin),
                    bonusBalanceText = "%.2f USDT".format(portfolio.bonusBalance),
                    survivalScore = survival.score,
                    survivalLevel = survival.level,
                    survivalMessage = survival.message,
                    bufferPercentText = "BTC %.1f%% 하락까지 버팀".format(survival.bufferPercent),
                    activeStrategyCount = alerts.count { it.isActive },
                    recentAlerts = history.take(3).map { it.toUiModel() },
                    positions = positions.map { position ->
                        val pnl = calculatePnlUseCase(position)
                        PositionUiModel(
                            id = position.id,
                            symbol = position.symbol,
                            side = position.side.name,
                            markPrice = "%.2f".format(position.markPrice),
                            entryPrice = "%.2f".format(position.entryPrice),
                            pnlText = "%.2f USDT".format(pnl),
                            riskLabel = if (pnl >= 0) "양호" else "주의"
                        )
                    },
                    isLoading = false
                )
            }.collect { _uiState.value = it }
        }
    }

    private fun observeSymbolsForStreaming() {
        viewModelScope.launch {
            portfolioRepository.observePositions().collect { positions ->
                val symbols = positions.map { it.symbol }.distinct()
                if (symbols.isEmpty()) {
                    priceRepository.stop()
                } else {
                    priceRepository.startPriceStream(symbols)
                }
            }
        }
    }

    override fun onCleared() {
        priceRepository.stop()
        super.onCleared()
    }
}
