package com.marginguard.service.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

object NotificationChannelFactory {
    const val CHANNEL_SCENARIO_ALERT = "scenario_alert_channel"
    const val CHANNEL_SURVIVAL_RISK = "survival_risk_channel"

    fun create(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return

        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val scenarioChannel = NotificationChannel(
            CHANNEL_SCENARIO_ALERT,
            "시나리오 알림",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "가격 도달 시 행동 지침 알림"
        }

        val survivalChannel = NotificationChannel(
            CHANNEL_SURVIVAL_RISK,
            "생존 위험 알림",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "가용 마진 및 생존 지수 악화 경고"
        }

        manager.createNotificationChannel(scenarioChannel)
        manager.createNotificationChannel(survivalChannel)
    }
}
