package com.marginguard.service.notification

import android.app.NotificationManager
import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import androidx.core.app.NotificationCompat
import com.marginguard.domain.notification.SurvivalRiskNotifier
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SurvivalRiskNotifierImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : SurvivalRiskNotifier {
    override fun showRiskAlert(title: String, message: String, level: String) {
        val builder = NotificationCompat.Builder(context, NotificationChannelFactory.CHANNEL_SURVIVAL_RISK)
            .setSmallIcon(android.R.drawable.stat_notify_error)
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        val notificationId = when (level) {
            "CRITICAL" -> 9001
            "DANGER" -> 9002
            "CAUTION" -> 9003
            else -> 9004
        }

        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(notificationId, builder.build())
    }
}
