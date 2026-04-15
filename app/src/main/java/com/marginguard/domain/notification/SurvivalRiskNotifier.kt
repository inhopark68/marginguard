package com.marginguard.domain.notification

interface SurvivalRiskNotifier {
    fun showRiskAlert(
        title: String,
        message: String,
        level: String
    )
}
