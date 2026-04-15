package com.marginguard.domain.engine

import com.marginguard.domain.model.AlertHistory
import com.marginguard.domain.model.PriceTick
import com.marginguard.domain.notification.AlertNotifier
import com.marginguard.domain.repository.AlertRepository
import com.marginguard.domain.usecase.BuildActionGuideUseCase
import com.marginguard.domain.usecase.DetectPriceCrossUseCase
import com.marginguard.domain.usecase.ShouldProcessTickUseCase
import com.marginguard.domain.usecase.ShouldTriggerAlertUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ScenarioAlertEngine @Inject constructor(
    private val alertRepository: AlertRepository,
    private val detectPriceCrossUseCase: DetectPriceCrossUseCase,
    private val shouldProcessTickUseCase: ShouldProcessTickUseCase,
    private val shouldTriggerAlertUseCase: ShouldTriggerAlertUseCase,
    private val buildActionGuideUseCase: BuildActionGuideUseCase,
    private val alertNotifier: AlertNotifier
) {
    private val scope = CoroutineScope(Dispatchers.IO)

    fun onPriceUpdate(tick: PriceTick) {
        scope.launch {
            if (!shouldProcessTickUseCase(tick.symbol, tick.eventTime)) return@launch

            val alerts = alertRepository.observeActiveAlerts().first()
            alerts.filter { it.symbol == tick.symbol }.forEach { alert ->
                if (!detectPriceCrossUseCase(alert, tick)) return@forEach
                val lastHistory = alertRepository.getLastHistoryByScenarioId(alert.id)
                val canTrigger = shouldTriggerAlertUseCase(alert, lastHistory, tick.eventTime)
                if (!canTrigger) return@forEach

                val finalMessage = buildActionGuideUseCase(alert)
                alertNotifier.showScenarioAlert(
                    alertId = alert.id,
                    scenarioId = alert.id,
                    title = alert.title,
                    message = finalMessage,
                    symbol = alert.symbol
                )

                alertRepository.insertHistory(
                    AlertHistory(
                        scenarioId = alert.id,
                        symbol = alert.symbol,
                        triggeredPrice = tick.currentPrice,
                        triggeredAt = tick.eventTime,
                        scenarioTitle = alert.title
                    )
                )

                if (!alert.repeatEnabled) {
                    alertRepository.setAlertActive(alert.id, false)
                }
            }
        }
    }
}
