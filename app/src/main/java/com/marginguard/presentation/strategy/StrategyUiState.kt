package com.marginguard.presentation.strategy

import com.marginguard.domain.model.ActionType
import com.marginguard.domain.model.AlertTriggerType

data class StrategyUiState(
    val alertId: Long? = null,
    val isEditMode: Boolean = false,
    val isActive: Boolean = true,
    val symbol: String = "BTCUSDT",
    val triggerType: AlertTriggerType = AlertTriggerType.ABOVE,
    val triggerPriceInput: String = "",
    val titleInput: String = "",
    val messageInput: String = "",
    val actionType: ActionType = ActionType.TAKE_PROFIT,
    val actionPercentInput: String = "",
    val repeatEnabled: Boolean = false,
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val saveSuccess: Boolean = false,
    val errorMessage: String? = null
)
