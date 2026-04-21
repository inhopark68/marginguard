package com.marginguard.domain.usecase.alert

import com.marginguard.core.engine.ScenarioAlertEvaluator
import com.marginguard.domain.repository.AlertRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.first

class EvaluateAlertsUseCase @Inject constructor(
    private val alertRepository: AlertRepository,
    private val scenarioAlertEvaluator: ScenarioAlertEvaluator,
    private val triggerScenarioAlertUseCase: TriggerScenarioAlertUseCase
) {
    suspend operator fun invoke(symbol: String, currentPrice: Double) {
        val alerts = alertRepository.observeActiveAlerts().first()

        alerts
            .asSequence()
            .filter { it.isActive }
            .filter { it.symbol.equals(symbol, ignoreCase = true) }
            .forEach { alert ->
                val shouldTrigger = scenarioAlertEvaluator.shouldTrigger(
                    triggerType = alert.triggerType,
                    triggerPrice = alert.triggerPrice,
                    currentPrice = currentPrice
                )

                if (shouldTrigger) {
                    triggerScenarioAlertUseCase(
                        alert = alert,
                        currentPrice = currentPrice
                    )
                }
            }
    }
}