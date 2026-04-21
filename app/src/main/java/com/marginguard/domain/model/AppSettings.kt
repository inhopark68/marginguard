package com.marginguard.domain.model

data class AppSettings(
    val survivalCautionThreshold: Int = 50,
    val survivalDangerThreshold: Int = 30,
    val survivalCriticalThreshold: Int = 10,
    val survivalAlertCooldownMinutes: Int = 5,
    val defaultSnoozeMinutes: Int = 10
)