package com.marginguard.domain.usecase

import com.marginguard.domain.model.AlertTriggerType
import com.marginguard.domain.model.ScenarioAlert
import javax.inject.Inject
import com.marginguard.domain.model.Position

class EvaluateScenarioAlertUseCase @Inject constructor() {
    operator fun invoke(alert: ScenarioAlert, currentPrice: Double): Boolean {
        return when (alert.triggerType) {
            AlertTriggerType.ABOVE -> currentPrice >= alert.triggerPrice
            AlertTriggerType.BELOW -> currentPrice <= alert.triggerPrice
        }
    }
}
