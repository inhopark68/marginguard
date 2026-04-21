package com.marginguard.presentation.strategylist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.marginguard.domain.repository.StrategyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class StrategyListViewModel @Inject constructor(
    private val strategyRepository: StrategyRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(StrategyListUiState())
    val uiState = _uiState.asStateFlow()

    private var observeJob: Job? = null

    init {
        observeStrategies()
    }

    fun clearErrorMessage() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    private fun observeStrategies() {
        observeJob?.cancel()
        observeJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            strategyRepository.observeStrategies()
                .catch { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = throwable.message ?: "전략 목록을 불러오지 못했습니다."
                        )
                    }
                }
                .collect { strategies ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = null,
                            items = strategies.map { strategy ->
                                StrategyListItemUiModel(
                                    id = strategy.id,
                                    title = strategy.title,
                                    symbol = strategy.symbol,
                                    triggerTypeText = strategy.triggerType,
                                    triggerPriceText = strategy.triggerPrice.toString(),
                                    isActiveText = if (strategy.isActive) "활성" else "비활성"
                                )
                            }
                        )
                    }
                }
        }
    }
}