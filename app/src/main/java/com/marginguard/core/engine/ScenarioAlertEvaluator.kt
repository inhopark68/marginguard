package com.marginguard.core.engine

import com.marginguard.domain.model.AlertTriggerType
import javax.inject.Inject

class ScenarioAlertEvaluator @Inject constructor() {

    fun shouldTrigger(
        triggerType: AlertTriggerType,
        triggerPrice: Double,
        currentPrice: Double
    ): Boolean {
        return when (triggerType) {
            AlertTriggerType.ABOVE -> currentPrice >= triggerPrice
            AlertTriggerType.BELOW -> currentPrice <= triggerPrice
        }
    }
}