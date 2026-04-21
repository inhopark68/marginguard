import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import com.marginguard.domain.model.PriceTick

class BtccViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(BtccUiState())
    val uiState: StateFlow<BtccUiState> = _uiState

    fun selectSymbol(symbol: String) {
        _uiState.update {
            it.copy(
                symbol = symbol,
                isLoading = true,
                error = null
            )
        }

        // 실제로는 여기서 해당 심볼 웹소켓/API 재연결
    }

    fun onPriceUpdate(tick: PriceTick) {
        val oldPrice = _uiState.value.price
        val newPrice = tick.price

        val direction = when {
            oldPrice == null -> PriceDirection.NONE
            newPrice > oldPrice -> PriceDirection.UP
            newPrice < oldPrice -> PriceDirection.DOWN
            else -> PriceDirection.NONE
        }

        val changePercent = if (oldPrice != null && oldPrice != 0.0) {
            ((newPrice - oldPrice) / oldPrice) * 100.0
        } else {
            null
        }

        _uiState.value = _uiState.value.copy(
            price = newPrice,
            previousPrice = oldPrice,
            priceDirection = direction,
            changePercent = changePercent,
            isLoading = false,
            error = null
        )
    }

    fun setError(message: String) {
        _uiState.update {
            it.copy(
                isLoading = false,
                error = message
            )
        }
    }
}