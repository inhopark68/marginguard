package com.marginguard.presentation.history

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
import com.marginguard.domain.model.Position

@HiltViewModel
class AlertHistoryViewModel @Inject constructor(
    private val alertRepository: AlertRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AlertHistoryUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeHistory()
    }

    fun onEvent(event: AlertHistoryEvent) {
        when (event) {
            AlertHistoryEvent.ErrorMessageConsumed -> _uiState.update { it.copy(errorMessage = null) }
        }
    }

    private fun observeHistory() {
        viewModelScope.launch {
            alertRepository.observeAlertHistory()
                .catch { throwable ->
                    _uiState.update {
                        it.copy(isLoading = false, errorMessage = throwable.message ?: "알림 히스토리를 불러오지 못했습니다.")
                    }
                }
                .collect { history ->
                    _uiState.value = AlertHistoryUiState(
                        items = history.map { it.toUiModel() },
                        isLoading = false
                    )
                }
        }
    }
}
