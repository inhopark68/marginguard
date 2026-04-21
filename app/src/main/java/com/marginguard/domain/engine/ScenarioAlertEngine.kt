package com.marginguard.domain.engine

import com.marginguard.domain.model.PriceTick
import com.marginguard.domain.model.ScenarioAlert

class ScenarioAlertEngine {

    fun shouldTrigger(
        alert: ScenarioAlert,
        tick: PriceTick
    ): Boolean {
        return when (alert.triggerType) {
            com.marginguard.domain.model.AlertTriggerType.ABOVE ->
                tick.price >= alert.triggerPrice

            com.marginguard.domain.model.AlertTriggerType.BELOW ->
                tick.price <= alert.triggerPrice
        }
    }
}