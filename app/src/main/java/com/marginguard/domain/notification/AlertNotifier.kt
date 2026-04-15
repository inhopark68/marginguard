package com.marginguard.domain.notification

interface AlertNotifier {
    fun showScenarioAlert(
        alertId: Long,
        scenarioId: Long,
        title: String,
        message: String,
        symbol: String
    )

    fun cancel(alertId: Long)
}
