package com.marginguard.domain.model

data class ScenarioAlert(
    val id: Long = 0L,
    val symbol: String,
    val triggerType: AlertTriggerType,
    val triggerPrice: Double,
    val title: String,
    val message: String,
    val actionType: ActionType,
    val actionPercent: Int? = null,
    val repeatEnabled: Boolean = false,
    val isActive: Boolean = true
)
