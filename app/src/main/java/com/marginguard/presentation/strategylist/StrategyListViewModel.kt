package com.marginguard.presentation.strategylist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.marginguard.domain.repository.AlertRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class StrategyListViewModel @Inject constructor(
    private val alertRepository: AlertRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(StrategyListUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeAlerts()
    }

    fun onEvent(event: StrategyListEvent) {
        when (event) {
            is StrategyListEvent.ToggleActive -> toggleActive(event.id, event.isActive)
            is StrategyListEvent.DeleteClicked -> deleteAlert(event.id)
            StrategyListEvent.ErrorMessageConsumed -> _uiState.update { it.copy(errorMessage = null) }
        }
    }

    private fun observeAlerts() {
        viewModelScope.launch {
            alertRepository.observeAllAlerts()
                .catch { throwable ->
                    _uiState.update {
                        it.copy(isLoading = false, errorMessage = throwable.message ?: "전략 목록을 불러오지 못했습니다.")
                    }
                }
                .collect { alerts ->
                    _uiState.value = StrategyListUiState(
                        items = alerts.map { it.toListItemUiModel() },
                        isLoading = false
                    )
                }
        }
    }

    private fun toggleActive(id: Long, isActive: Boolean) {
        viewModelScope.launch {
            runCatching { alertRepository.setAlertActive(id, isActive) }
                .onFailure { throwable ->
                    _uiState.update { it.copy(errorMessage = throwable.message ?: "활성 상태 변경에 실패했습니다.") }
                }
        }
    }

    private fun deleteAlert(id: Long) {
        viewModelScope.launch {
            runCatching {
                val alert = alertRepository.getAlertById(id) ?: return@runCatching
                alertRepository.deleteAlert(alert)
            }.onFailure { throwable ->
                _uiState.update { it.copy(errorMessage = throwable.message ?: "전략 삭제에 실패했습니다.") }
            }
        }
    }
}
