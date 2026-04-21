import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState

@Composable
fun BtccRoute(
    viewModel: BtccViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    BtccScreen(
        uiState = uiState,
        onSelectSymbol = viewModel::selectSymbol
    )
}

@Composable
fun BtccScreen(
    uiState: BtccUiState,
    onSelectSymbol: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "BTCC Price Tracker",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "현재 심볼: ${uiState.symbol}",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(uiState.symbols) { symbol ->
                Button(
                    onClick = { onSelectSymbol(symbol) }
                ) {
                    Text(text = symbol)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        when {
            uiState.isLoading -> {
                CircularProgressIndicator()
            }

            uiState.error != null -> {
                Text(
                    text = uiState.error,
                    color = MaterialTheme.colorScheme.error
                )
            }

            else -> {
                val priceText = uiState.price?.let { String.format("%.2f", it) } ?: "-"
                val changeText = uiState.changePercent?.let { String.format("%.2f%%", it) } ?: "-"

                Text(
                    text = "현재 가격: $priceText",
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "변동률: $changeText",
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = when (uiState.priceDirection) {
                        PriceDirection.UP -> "상승"
                        PriceDirection.DOWN -> "하락"
                        PriceDirection.NONE -> "변동 없음"
                    },
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "이전 가격: ${uiState.previousPrice?.let { String.format("%.2f", it) } ?: "-"}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}