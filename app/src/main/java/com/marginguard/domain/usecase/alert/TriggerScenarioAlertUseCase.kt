package com.marginguard.domain.usecase.alert

import android.content.Context
import com.marginguard.core.event.AppEvent
import com.marginguard.core.event.AppEventBus
import com.marginguard.domain.model.ScenarioAlert
import com.marginguard.domain.repository.AlertRepository
import com.marginguard.service.notification.AlertNotificationManager
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class TriggerScenarioAlertUseCase @Inject constructor(
    private val alertRepository: AlertRepository,
    private val recordAlertHistoryUseCase: RecordAlertHistoryUseCase,
    private val appEventBus: AppEventBus,
    private val alertNotificationManager: AlertNotificationManager,
    @ApplicationContext private val context: Context
) {
    suspend operator fun invoke(
        alert: ScenarioAlert,
        currentPrice: Double
    ) {
        val historyId = recordAlertHistoryUseCase(
            alert = alert,
            currentPrice = currentPrice
        )

        if (!alert.repeatEnabled) {
            alertRepository.setAlertActive(
                alertId = alert.id,
                isActive = false
            )
        }

        alertNotificationManager.showScenarioAlert(
            context = context,
            alertId = historyId,
            title = alert.title.ifBlank { "${alert.symbol} alert" },
            message = alert.message.ifBlank {
                "${alert.symbol} triggered at $currentPrice"
            }
        )

        appEventBus.emit(
            AppEvent.AlertTriggered(
                alertId = historyId,
                symbol = alert.symbol
            )
        )
    }
}