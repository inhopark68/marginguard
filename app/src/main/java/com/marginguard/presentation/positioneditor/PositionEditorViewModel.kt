package com.marginguard.presentation.positioneditor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.marginguard.domain.model.Position
import com.marginguard.domain.repository.MarketRepository
import com.marginguard.domain.repository.PortfolioRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class PositionEditorViewModel @Inject constructor(
    private val portfolioRepository: PortfolioRepository,
    private val marketRepository: MarketRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PositionEditorUiState())
    val uiState: StateFlow<PositionEditorUiState> = _uiState.asStateFlow()

    private var markPriceJob: Job? = null

    companion object {
        private const val KRW_PER_USDT = 1350.0
    }

    init {
        loadSymbols()
    }

    fun loadSymbols() {
        viewModelScope.launch {
            _uiState.update { it.copy(isSymbolLoading = true, errorMessage = null) }

            runCatching {
                marketRepository.getSymbols()
            }.onSuccess { symbols ->
                _uiState.update {
                    it.copy(
                        availableSymbols = symbols,
                        filteredSymbols = symbols.take(20),
                        isSymbolLoading = false
                    )
                }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        isSymbolLoading = false,
                        errorMessage = throwable.message ?: "심볼 목록을 불러오지 못했습니다."
                    )
                }
            }
        }
    }

    fun onSymbolChange(value: String) {
        val query = value.uppercase()

        _uiState.update { state ->
            state.copy(
                symbolQuery = query,
                filteredSymbols = filterSymbols(state.availableSymbols, query),
                errorMessage = null
            )
        }
    }

    fun onSymbolSelected(symbol: String) {
        _uiState.update {
            it.copy(
                symbol = symbol,
                symbolQuery = symbol,
                filteredSymbols = emptyList(),
                errorMessage = null
            )
        }
        refreshMarkPrice()
    }

    fun onEntryPriceChange(value: String) {
        _uiState.value = _uiState.value.copy(
            entryPrice = value,
            errorMessage = null
        )
    }

    fun onQuantityChange(value: String) {
        _uiState.value = _uiState.value.copy(
            quantityInput = value,
            errorMessage = null
        )
    }

    fun onQuantityInputTypeChange(value: QuantityInputType) {
        _uiState.value = _uiState.value.copy(
            quantityInputType = value,
            errorMessage = null
        )
    }

    fun onSideChange(value: String) {
        _uiState.value = _uiState.value.copy(
            side = value,
            errorMessage = null
        )
    }

    fun onLeverageChange(value: String) {
        _uiState.value = _uiState.value.copy(
            leverage = value,
            errorMessage = null
        )
    }

    fun onTakeProfitPriceChange(value: String) {
        _uiState.value = _uiState.value.copy(
            takeProfitPrice = value,
            errorMessage = null
        )
    }

    fun onStopLossPriceChange(value: String) {
        _uiState.value = _uiState.value.copy(
            stopLossPrice = value,
            errorMessage = null
        )
    }

    fun onExchangeChange(value: String) {
        _uiState.value = _uiState.value.copy(
            exchange = value,
            errorMessage = null
        )
        if (_uiState.value.symbol.isNotBlank()) {
            refreshMarkPrice()
        }
    }

    fun onMarkPriceChange(value: String) {
        _uiState.value = _uiState.value.copy(
            markPrice = value,
            errorMessage = null
        )
    }

    fun onErrorMessageShown() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }

    private fun refreshMarkPrice() {
        val symbol = _uiState.value.symbol.trim()

        if (symbol.isBlank()) {
            _uiState.value = _uiState.value.copy(isMarkPriceLoading = false)
            return
        }

        markPriceJob?.cancel()
        markPriceJob = viewModelScope.launch {
            delay(400)

            _uiState.value = _uiState.value.copy(isMarkPriceLoading = true)

            runCatching {
                requestMarkPrice(symbol)
            }.onSuccess { price ->
                if (price != null) {
                    _uiState.value = _uiState.value.copy(
                        markPrice = price.toString(),
                        isMarkPriceLoading = false
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isMarkPriceLoading = false
                    )
                }
            }.onFailure { throwable ->
                _uiState.value = _uiState.value.copy(
                    isMarkPriceLoading = false,
                    errorMessage = throwable.message ?: "현재가를 불러오지 못했습니다."
                )
            }
        }
    }

    private suspend fun requestMarkPrice(symbol: String): Double? {
        val normalized = normalizeSymbol(symbol)
        return marketRepository.getCurrentPrice(normalized).toDoubleOrNull()
    }

    private fun normalizeSymbol(symbol: String): String {
        val cleaned = symbol.uppercase().replace("/", "").trim()
        return if (cleaned.endsWith("USDT")) cleaned else "${cleaned}USDT"
    }

    private fun filterSymbols(
        symbols: List<String>,
        query: String
    ): List<String> {
        if (query.isBlank()) return symbols.take(20)

        return symbols
            .filter { it.contains(query, ignoreCase = true) }
            .take(20)
    }

    fun save(
        positionId: Long?,
        onSuccess: () -> Unit
    ) {
        val state = _uiState.value

        val symbol = state.symbol.trim()
        val entryPrice = state.entryPrice.toDoubleOrNull()
        val inputQuantity = state.quantityInput.toDoubleOrNull()
        val leverage = state.leverage.toDoubleOrNull()
        val takeProfitPrice = state.takeProfitPrice.toDoubleOrNull()
        val stopLossPrice = state.stopLossPrice.toDoubleOrNull()
        val markPrice = state.markPrice.toDoubleOrNull()

        if (symbol.isBlank()) {
            _uiState.value = state.copy(errorMessage = "종목명을 선택하세요.")
            return
        }

        if (entryPrice == null || entryPrice <= 0.0) {
            _uiState.value = state.copy(errorMessage = "진입가 오류")
            return
        }

        if (inputQuantity == null || inputQuantity <= 0.0) {
            _uiState.value = state.copy(errorMessage = "수량 오류")
            return
        }

        if (leverage == null || leverage <= 0.0) {
            _uiState.value = state.copy(errorMessage = "레버리지 오류")
            return
        }

        if (markPrice == null || markPrice <= 0.0) {
            _uiState.value = state.copy(errorMessage = "현재가 오류")
            return
        }

        if (state.takeProfitPrice.isNotBlank() && (takeProfitPrice == null || takeProfitPrice <= 0.0)) {
            _uiState.value = state.copy(errorMessage = "익절가 오류")
            return
        }

        if (state.stopLossPrice.isNotBlank() && (stopLossPrice == null || stopLossPrice <= 0.0)) {
            _uiState.value = state.copy(errorMessage = "손절가 오류")
            return
        }

        val quantityBtc = when (state.quantityInputType) {
            QuantityInputType.BTC -> inputQuantity
            QuantityInputType.USDT -> inputQuantity / entryPrice
            QuantityInputType.KRW -> {
                val usdtValue = inputQuantity / KRW_PER_USDT
                usdtValue / entryPrice
            }
        }

        if (quantityBtc <= 0.0) {
            _uiState.value = state.copy(errorMessage = "환산된 수량 오류")
            return
        }

        viewModelScope.launch {
            _uiState.value = state.copy(
                isSaving = true,
                errorMessage = null
            )

            runCatching {
                val position = createPosition(
                    positionId = positionId,
                    symbol = symbol,
                    side = state.side,
                    entryPrice = entryPrice,
                    markPrice = markPrice,
                    quantity = quantityBtc,
                    leverage = leverage,
                    takeProfitPrice = takeProfitPrice,
                    stopLossPrice = stopLossPrice,
                    exchange = state.exchange
                )

                if (positionId == null) {
                    portfolioRepository.insertPosition(position)
                } else {
                    portfolioRepository.updatePosition(position)
                }
            }.onSuccess {
                _uiState.value = _uiState.value.copy(isSaving = false)
                onSuccess()
            }.onFailure { throwable ->
                _uiState.value = _uiState.value.copy(
                    isSaving = false,
                    errorMessage = throwable.message ?: "포지션 저장에 실패했습니다."
                )
            }
        }
    }

    private fun createPosition(
        positionId: Long?,
        symbol: String,
        side: String,
        entryPrice: Double,
        markPrice: Double,
        quantity: Double,
        leverage: Double,
        takeProfitPrice: Double?,
        stopLossPrice: Double?,
        exchange: String
    ): Position {
        return Position(
            id = positionId ?: 0L,
            symbol = symbol,
            side = side,
            entryPrice = entryPrice,
            markPrice = markPrice,
            quantity = quantity,
            leverage = leverage,
            marginUsed = entryPrice * quantity,
            takeProfitPrice = takeProfitPrice,
            stopLossPrice = stopLossPrice,
            exchange = exchange
        )
    }
}