package com.marginguard.presentation.main

import com.marginguard.domain.model.Portfolio
import com.marginguard.domain.model.Position
import com.marginguard.domain.model.SurvivalRiskLevel

data class MainUiState(
    val positions: List<Position> = emptyList(),
    val portfolio: Portfolio? = null,
    val survivalScore: Int? = null,
    val survivalLevel: SurvivalRiskLevel? = null,
    val survivalBufferPercent: Double? = null,
    val survivalMessage: String? = null
)