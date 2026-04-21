package com.marginguard.presentation.settings

import com.marginguard.domain.model.AppSettings

data class SettingsUiState(
    val cautionThresholdText: String = "40",
    val dangerThresholdText: String = "20",
    val criticalThresholdText: String = "0",
    val alertCooldownMinutesText: String = "5",
    val defaultSnoozeMinutesText: String = "15",
    val isSaving: Boolean = false,
    val saveMessage: String? = null,
    val errorMessage: String? = null
) {
    companion object {
        fun from(settings: AppSettings): SettingsUiState {
            return SettingsUiState(
                cautionThresholdText = settings.survivalCautionThreshold.toString(),
                dangerThresholdText = settings.survivalDangerThreshold.toString(),
                criticalThresholdText = settings.survivalCriticalThreshold.toString(),
                alertCooldownMinutesText = settings.survivalAlertCooldownMinutes.toString(),
                defaultSnoozeMinutesText = settings.defaultSnoozeMinutes.toString()
            )
        }
    }
}
