package com.marginguard.presentation.strategy

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.marginguard.data.btcc.BtccRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class StrategyViewModel @Inject constructor(
    private val btccRepository: BtccRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(StrategyUiState())
    val uiState: StateFlow<StrategyUiState> = _uiState

    fun onSymbolChanged(symbol: String) {
        _uiState.update { it.copy(symbol = symbol.uppercase()) }
    }

    fun refreshCurrentPrice() {
        val symbol = _uiState.value.symbol
        if (symbol.isBlank()) return

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isPriceRefreshing = true,
                    errorMessage = null
                )
            }

            runCatching {
                btccRepository.getTickerPrice(symbol)
            }.onSuccess { price ->
                _uiState.update {
                    it.copy(
                        currentPriceText = price,
                        isPriceRefreshing = false
                    )
                }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        isPriceRefreshing = false,
                        errorMessage = throwable.message ?: "시세 조회 실패"
                    )
                }
            }
        }
    }

    fun loadBalances(
        onResult: (List<String>) -> Unit
    ) {
        viewModelScope.launch {
            runCatching {
                btccRepository.getBalances()
            }.onSuccess { balances ->
                onResult(
                    balances.mapNotNull {
                        val asset = it.asset ?: return@mapNotNull null
                        val available = it.available ?: it.balance ?: "0"
                        "$asset: $available"
                    }
                )
            }.onFailure { throwable ->
                onResult(listOf("오류: ${throwable.message ?: "잔액 조회 실패"}"))
            }
        }
    }
}