package com.marginguard.service.notification

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import android.content.Intent
import androidx.core.app.NotificationCompat
import com.marginguard.domain.notification.AlertNotifier
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AlertNotifierImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : AlertNotifier {

    override fun showScenarioAlert(
        alertId: Long,
        scenarioId: Long,
        title: String,
        message: String,
        symbol: String
    ) {
        val builder = NotificationCompat.Builder(context, NotificationChannelFactory.CHANNEL_SCENARIO_ALERT)
            .setSmallIcon(android.R.drawable.stat_notify_more)
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .addAction(0, "익절/정리 완료", buildReceiverIntent(AlertAction.ACTION_DONE, alertId, scenarioId, symbol, (alertId * 10 + 1).toInt()))
            .addAction(0, "무시", buildReceiverIntent(AlertAction.ACTION_IGNORE, alertId, scenarioId, symbol, (alertId * 10 + 2).toInt()))
            .addAction(0, "10분 뒤 다시", buildReceiverIntent(AlertAction.ACTION_SNOOZE, alertId, scenarioId, symbol, (alertId * 10 + 3).toInt()))

        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(alertId.toInt(), builder.build())
    }

    override fun cancel(alertId: Long) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.cancel(alertId.toInt())
    }

    private fun buildReceiverIntent(
        action: String,
        alertId: Long,
        scenarioId: Long,
        symbol: String,
        requestCode: Int
    ): PendingIntent {
        val intent = Intent(context, AlertActionReceiver::class.java).apply {
            this.action = action
            putExtra(AlertAction.EXTRA_ALERT_ID, alertId)
            putExtra(AlertAction.EXTRA_SCENARIO_ID, scenarioId)
            putExtra(AlertAction.EXTRA_SYMBOL, symbol)
        }
        return PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }
}
