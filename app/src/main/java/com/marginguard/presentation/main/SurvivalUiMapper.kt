package com.marginguard.presentation.main

import androidx.compose.ui.graphics.Color
import com.marginguard.domain.model.SurvivalRiskLevel

fun SurvivalRiskLevel.toColor(): Color = when (this) {
    SurvivalRiskLevel.SAFE -> SurvivalColors.Safe
    SurvivalRiskLevel.CAUTION -> SurvivalColors.Caution
    SurvivalRiskLevel.DANGER -> SurvivalColors.Danger
    SurvivalRiskLevel.CRITICAL -> SurvivalColors.Critical
}
