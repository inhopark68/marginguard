package com.marginguard

import android.app.Application
import com.marginguard.service.notification.NotificationChannelFactory
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MarginGuardApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        NotificationChannelFactory.create(this)
    }
}
