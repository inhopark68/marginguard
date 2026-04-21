package com.marginguard.presentation.portfolio

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.marginguard.domain.model.Portfolio
import com.marginguard.domain.repository.PortfolioRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class PortfolioViewModel @Inject constructor(
    private val portfolioRepository: PortfolioRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PortfolioUiState())
    val uiState = _uiState.asStateFlow()

    fun onEvent(event: PortfolioEvent) {
        when (event) {
            PortfolioEvent.Initialize -> initialize()
            is PortfolioEvent.TotalAssetChanged -> _uiState.update {
                it.copy(totalAssetInput = event.value, errorMessage = null)
            }
            is PortfolioEvent.AvailableMarginChanged -> _uiState.update {
                it.copy(availableMarginInput = event.value, errorMessage = null)
            }
            is PortfolioEvent.UsedMarginChanged -> _uiState.update {
                it.copy(usedMarginInput = event.value, errorMessage = null)
            }
            is PortfolioEvent.BonusBalanceChanged -> _uiState.update {
                it.copy(bonusBalanceInput = event.value, errorMessage = null)
            }
            PortfolioEvent.SaveClicked -> savePortfolio()
            PortfolioEvent.SaveSuccessConsumed -> _uiState.update { it.copy(saveSuccess = false) }
            PortfolioEvent.ErrorMessageShown -> _uiState.update { it.copy(errorMessage = null) }
        }
    }

    private fun initialize() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            runCatching {
                portfolioRepository.getPortfolio()
            }.onSuccess { portfolio ->
                _uiState.value = PortfolioUiState(
                    totalAssetInput = portfolio?.totalAsset?.toEditableString().orEmpty(),
                    availableMarginInput = portfolio?.availableMargin?.toEditableString().orEmpty(),
                    usedMarginInput = portfolio?.usedMargin?.toEditableString().orEmpty(),
                    bonusBalanceInput = portfolio?.bonusBalance?.toEditableString().orEmpty(),
                    isLoading = false
                )
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = throwable.message ?: "포트폴리오를 불러오지 못했습니다."
                    )
                }
            }
        }
    }

    private fun savePortfolio() {
        val state = _uiState.value

        val totalAsset = state.totalAssetInput.toDoubleOrNull()
        val availableMargin = state.availableMarginInput.toDoubleOrNull()
        val usedMargin = state.usedMarginInput.toDoubleOrNull()
        val bonusBalance = state.bonusBalanceInput.toDoubleOrNull() ?: 0.0

        val error = when {
            totalAsset == null || totalAsset < 0.0 -> "총 자산을 올바르게 입력해 주세요."
            availableMargin == null || availableMargin < 0.0 -> "가용 마진을 올바르게 입력해 주세요."
            usedMargin == null || usedMargin < 0.0 -> "사용 마진을 올바르게 입력해 주세요."
            availableMargin + usedMargin > totalAsset && totalAsset > 0.0 -> "가용 마진과 사용 마진의 합이 총 자산보다 큽니다."
            else -> null
        }

        if (error != null) {
            _uiState.update { it.copy(errorMessage = error) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            runCatching {
                portfolioRepository.upsertPortfolio(
                    Portfolio(
                        totalAsset = totalAsset!!,
                        availableMargin = availableMargin!!,
                        usedMargin = usedMargin!!,
                        bonusBalance = bonusBalance
                    )
                )
            }.onSuccess {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        saveSuccess = true
                    )
                }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage = throwable.message ?: "포트폴리오 저장에 실패했습니다."
                    )
                }
            }
        }
    }
}

private fun Double.toEditableString(): String {
    return if (this % 1.0 == 0.0) {
        this.toLong().toString()
    } else {
        this.toString()
    }
}
