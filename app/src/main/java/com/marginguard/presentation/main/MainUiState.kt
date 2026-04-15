package com.marginguard.presentation.main

import com.marginguard.domain.model.SurvivalRiskLevel
import com.marginguard.presentation.history.AlertHistoryItemUiModel

data class PositionUiModel(
    val id: Long,
    val symbol: String,
    val side: String,
    val markPrice: String,
    val entryPrice: String,
    val pnlText: String,
    val riskLabel: String
)

data class MainUiState(
    val availableMarginText: String = "",
    val totalAssetText: String = "",
    val usedMarginText: String = "",
    val bonusBalanceText: String = "",
    val survivalScore: Int = 0,
    val survivalLevel: SurvivalRiskLevel = SurvivalRiskLevel.DANGER,
    val survivalMessage: String = "",
    val bufferPercentText: String = "",
    val activeStrategyCount: Int = 0,
    val recentAlerts: List<AlertHistoryItemUiModel> = emptyList(),
    val positions: List<PositionUiModel> = emptyList(),
    val isLoading: Boolean = true
)
