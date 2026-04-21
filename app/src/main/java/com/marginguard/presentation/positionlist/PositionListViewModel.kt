package com.marginguard.presentation.positionlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.marginguard.domain.repository.PortfolioRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class PositionListViewModel @Inject constructor(
    private val portfolioRepository: PortfolioRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PositionListUiState())
    val uiState = _uiState.asStateFlow()

    private var observeJob: Job? = null

    companion object {
        private const val KRW_PER_USDT = 1350.0
    }

    init {
        observePositions()
    }

    fun onEvent(event: PositionListEvent) {
        when (event) {
            PositionListEvent.Refresh -> observePositions()

            is PositionListEvent.DeleteClicked -> deletePosition(event.positionId)

            PositionListEvent.ErrorMessageShown -> {
                _uiState.update { it.copy(errorMessage = null) }
            }

            PositionListEvent.SuccessMessageShown -> {
                _uiState.update { it.copy(successMessage = null) }
            }

            is PositionListEvent.SavedMessageReceived -> {
                _uiState.update {
                    it.copy(
                        successMessage = if (event.isEditMode) {
                            "포지션이 수정되었습니다."
                        } else {
                            "포지션이 저장되었습니다."
                        }
                    )
                }
            }

            is PositionListEvent.QuantityUnitChanged -> {
                _uiState.update {
                    it.copy(quantityDisplayUnit = event.unit)
                }
            }
        }
    }

    private fun observePositions() {
        observeJob?.cancel()
        observeJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            portfolioRepository.observePositions()
                .catch { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = throwable.message ?: "포지션 목록을 불러오지 못했습니다."
                        )
                    }
                }
                .collect { positions ->
                    val items = positions.map { position ->
                        PositionListItemUiModel(
                            id = position.id,
                            symbol = position.symbol,
                            entryPrice = position.entryPrice,
                            quantity = position.quantity
                        )
                    }

                    val totalAssetUsdt = positions.sumOf { position ->
                        position.entryPrice * position.quantity
                    }

                    val totalAssetKrw = totalAssetUsdt * KRW_PER_USDT

                    val totalAssetBtc = positions.sumOf { position ->
                        position.quantity
                    }

                    _uiState.update { state ->
                        state.copy(
                            isLoading = false,
                            errorMessage = null,
                            items = items,
                            totalAssetUsdt = totalAssetUsdt,
                            totalAssetKrw = totalAssetKrw,
                            totalAssetBtc = totalAssetBtc
                        )
                    }
                }
        }
    }

    private fun deletePosition(positionId: Long) {
        viewModelScope.launch {
            runCatching {
                portfolioRepository.deletePosition(positionId)
            }.onSuccess {
                _uiState.update {
                    it.copy(successMessage = "포지션이 삭제되었습니다.")
                }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        errorMessage = throwable.message ?: "포지션 삭제에 실패했습니다."
                    )
                }
            }
        }
    }
}