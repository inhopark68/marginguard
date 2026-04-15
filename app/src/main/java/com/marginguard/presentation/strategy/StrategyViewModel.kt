package com.marginguard.presentation.strategy

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.marginguard.domain.model.ScenarioAlert
import com.marginguard.domain.repository.AlertRepository
import com.marginguard.domain.usecase.ValidateScenarioAlertInputUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class StrategyViewModel @Inject constructor(
    private val alertRepository: AlertRepository,
    private val validateScenarioAlertInputUseCase: ValidateScenarioAlertInputUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(StrategyUiState())
    val uiState = _uiState.asStateFlow()

    fun onEvent(event: StrategyFormEvent) {
        when (event) {
            is StrategyFormEvent.Initialize -> initialize(event.alertId)
            is StrategyFormEvent.SymbolChanged -> _uiState.update { it.copy(symbol = event.value.uppercase(), errorMessage = null) }
            is StrategyFormEvent.TriggerTypeChanged -> _uiState.update { it.copy(triggerType = event.value, errorMessage = null) }
            is StrategyFormEvent.TriggerPriceChanged -> _uiState.update { it.copy(triggerPriceInput = event.value, errorMessage = null) }
            is StrategyFormEvent.TitleChanged -> _uiState.update { it.copy(titleInput = event.value, errorMessage = null) }
            is StrategyFormEvent.MessageChanged -> _uiState.update { it.copy(messageInput = event.value, errorMessage = null) }
            is StrategyFormEvent.ActionTypeChanged -> _uiState.update { it.copy(actionType = event.value, errorMessage = null) }
            is StrategyFormEvent.ActionPercentChanged -> _uiState.update { it.copy(actionPercentInput = event.value, errorMessage = null) }
            is StrategyFormEvent.RepeatEnabledChanged -> _uiState.update { it.copy(repeatEnabled = event.value, errorMessage = null) }
            StrategyFormEvent.SaveClicked -> saveAlert()
            StrategyFormEvent.SaveSuccessConsumed -> _uiState.update { it.copy(saveSuccess = false) }
        }
    }

    private fun initialize(alertId: Long?) {
        if (alertId == null) {
            _uiState.value = StrategyUiState()
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            runCatching { alertRepository.getAlertById(alertId) }
                .onSuccess { alert ->
                    if (alert == null) {
                        _uiState.update { it.copy(isLoading = false, errorMessage = "전략을 찾을 수 없습니다.") }
                    } else {
                        _uiState.value = alert.toUiState()
                    }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(isLoading = false, errorMessage = throwable.message ?: "전략을 불러오지 못했습니다.")
                    }
                }
        }
    }

    private fun saveAlert() {
        val state = _uiState.value
        val validationError = validateScenarioAlertInputUseCase(
            symbol = state.symbol,
            triggerPriceInput = state.triggerPriceInput,
            title = state.titleInput,
            actionPercentInput = state.actionPercentInput
        )
        if (validationError != null) {
            _uiState.update { it.copy(errorMessage = validationError) }
            return
        }

        val triggerPrice = state.triggerPriceInput.toDouble()
        val actionPercent = state.actionPercentInput.toIntOrNull()

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }

            val scenarioAlert = ScenarioAlert(
                id = state.alertId ?: 0L,
                symbol = state.symbol,
                triggerType = state.triggerType,
                triggerPrice = triggerPrice,
                title = state.titleInput,
                message = state.messageInput,
                actionType = state.actionType,
                actionPercent = actionPercent,
                repeatEnabled = state.repeatEnabled,
                isActive = state.isActive
            )

            runCatching {
                if (state.isEditMode) {
                    alertRepository.updateAlert(scenarioAlert)
                } else {
                    alertRepository.insertAlert(scenarioAlert)
                }
            }.onSuccess {
                _uiState.update { it.copy(isSaving = false, saveSuccess = true) }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(isSaving = false, errorMessage = throwable.message ?: "저장 중 오류가 발생했습니다.")
                }
            }
        }
    }
}
