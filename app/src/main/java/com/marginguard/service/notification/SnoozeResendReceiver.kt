package com.marginguard.service.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.marginguard.domain.notification.AlertNotifier
import com.marginguard.domain.repository.AlertRepository
import com.marginguard.domain.usecase.BuildActionGuideUseCase
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class SnoozeResendReceiver : BroadcastReceiver() {

    @Inject lateinit var alertRepository: AlertRepository
    @Inject lateinit var alertNotifier: AlertNotifier
    @Inject lateinit var buildActionGuideUseCase: BuildActionGuideUseCase

    override fun onReceive(context: Context, intent: Intent) {
        val scenarioId = intent.getLongExtra(AlertAction.EXTRA_SCENARIO_ID, -1L)
        val alertId = intent.getLongExtra(AlertAction.EXTRA_ALERT_ID, -1L)
        if (scenarioId <= 0L || alertId <= 0L) return

        CoroutineScope(Dispatchers.IO).launch {
            val alert = alertRepository.getAlertById(scenarioId) ?: return@launch
            if (!alert.isActive) return@launch

            alertNotifier.showScenarioAlert(
                alertId = alertId,
                scenarioId = alert.id,
                title = "[다시 확인] ${alert.title}",
                message = buildActionGuideUseCase(alert),
                symbol = alert.symbol
            )
        }
    }
}
