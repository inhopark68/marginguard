package com.marginguard.service.notification

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent

object AlertSnoozeScheduler {
    fun schedule(context: Context, scenarioId: Long, alertId: Long, delayMinutes: Int) {
        val triggerAtMillis = System.currentTimeMillis() + delayMinutes * 60 * 1000L

        val intent = Intent(context, SnoozeResendReceiver::class.java).apply {
            putExtra(AlertAction.EXTRA_SCENARIO_ID, scenarioId)
            putExtra(AlertAction.EXTRA_ALERT_ID, alertId)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            stableRequestCode(scenarioId, alertId),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            triggerAtMillis,
            pendingIntent
        )
    }

    private fun stableRequestCode(vararg parts: Long): Int = parts.contentHashCode()
}
