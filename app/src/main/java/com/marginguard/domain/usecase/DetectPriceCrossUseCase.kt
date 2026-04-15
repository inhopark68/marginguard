package com.marginguard.domain.usecase

import com.marginguard.domain.model.AlertTriggerType
import com.marginguard.domain.model.PriceTick
import com.marginguard.domain.model.ScenarioAlert
import javax.inject.Inject

class DetectPriceCrossUseCase @Inject constructor() {
    operator fun invoke(alert: ScenarioAlert, tick: PriceTick): Boolean {
        val prev = tick.previousPrice ?: return false
        val curr = tick.currentPrice
        val target = alert.triggerPrice
        return when (alert.triggerType) {
            AlertTriggerType.ABOVE -> prev < target && curr >= target
            AlertTriggerType.BELOW -> prev > target && curr <= target
        }
    }
}
