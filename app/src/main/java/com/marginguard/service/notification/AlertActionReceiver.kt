package com.marginguard.service.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.marginguard.domain.notification.AlertNotifier
import com.marginguard.domain.repository.AlertRepository
import com.marginguard.domain.repository.SettingsRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class AlertActionReceiver : BroadcastReceiver() {

    @Inject lateinit var alertRepository: AlertRepository
    @Inject lateinit var alertNotifier: AlertNotifier
    @Inject lateinit var settingsRepository: SettingsRepository

    override fun onReceive(context: Context, intent: Intent) {
        val scenarioId = intent.getLongExtra(AlertAction.EXTRA_SCENARIO_ID, -1L)
        val alertId = intent.getLongExtra(AlertAction.EXTRA_ALERT_ID, -1L)

        if (scenarioId <= 0L || alertId <= 0L) return

        CoroutineScope(Dispatchers.IO).launch {
            when (intent.action) {
                AlertAction.ACTION_DONE -> {
                    alertRepository.updateLatestHistoryAction(scenarioId, "DONE")
                    alertRepository.setAlertActive(scenarioId, false)
                    alertNotifier.cancel(alertId)
                }

                AlertAction.ACTION_IGNORE -> {
                    alertRepository.updateLatestHistoryAction(scenarioId, "IGNORED")
                    alertNotifier.cancel(alertId)
                }

                AlertAction.ACTION_SNOOZE -> {
                    alertRepository.updateLatestHistoryAction(scenarioId, "SNOOZED")
                    alertNotifier.cancel(alertId)
                    val snoozeMinutes = settingsRepository.currentSettings().defaultSnoozeMinutes
                    AlertSnoozeScheduler.schedule(context, scenarioId, alertId, snoozeMinutes)
                }
            }
        }
    }
}
