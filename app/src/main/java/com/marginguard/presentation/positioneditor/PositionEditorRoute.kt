package com.marginguard.presentation.positioneditor

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun PositionEditorRoute(
    positionId: Long?,
    onSaved: () -> Unit,
    onNavigateBack: () -> Unit,
    onNavigateHome: () -> Unit,
    viewModel: PositionEditorViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            viewModel.onErrorMessageShown()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        containerColor = Color.White
    ) { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = Color.White
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                Text(
                    text = if (positionId == null) "포지션 추가" else "포지션 수정",
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = uiState.symbolQuery,
                    onValueChange = viewModel::onSymbolChange,
                    label = { Text("종목명") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                if (uiState.isSymbolLoading) {
                    Text("심볼 불러오는 중...", color = Color.Gray)
                    Spacer(modifier = Modifier.height(8.dp))
                }

                if (uiState.symbol.isNotBlank()) {
                    Text("선택된 종목: ${uiState.symbol}", color = Color.Black)
                    Spacer(modifier = Modifier.height(8.dp))
                }

                if (uiState.symbolQuery.isNotBlank() && uiState.filteredSymbols.isNotEmpty()) {
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        LazyColumn(
                            modifier = Modifier.height(200.dp)
                        ) {
                            items(uiState.filteredSymbols) { symbol ->
                                Text(
                                    text = symbol,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            viewModel.onSymbolSelected(symbol)
                                        }
                                        .padding(16.dp),
                                    color = Color.Black
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text("방향", color = Color.Black)

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    val isLongSelected = uiState.side == "LONG"
                    val isShortSelected = uiState.side == "SHORT"

                    Button(
                        onClick = { viewModel.onSideChange("LONG") },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isLongSelected) Color(0xFF1976D2) else Color.White,
                            contentColor = if (isLongSelected) Color.White else Color.Black
                        )
                    ) {
                        Text("LONG")
                    }

                    Button(
                        onClick = { viewModel.onSideChange("SHORT") },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isShortSelected) Color(0xFF1976D2) else Color.White,
                            contentColor = if (isShortSelected) Color.White else Color.Black
                        )
                    ) {
                        Text("SHORT")
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text("선택된 방향: ${uiState.side}", color = Color.Black)

                Spacer(modifier = Modifier.height(12.dp))

                Text("거래소", color = Color.Black)

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    val isBinanceSelected = uiState.exchange == "BINANCE"
                    val isBybitSelected = uiState.exchange == "BYBIT"

                    Button(
                        onClick = { viewModel.onExchangeChange("BINANCE") },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isBinanceSelected) Color(0xFF1976D2) else Color.White,
                            contentColor = if (isBinanceSelected) Color.White else Color.Black
                        )
                    ) {
                        Text("BINANCE")
                    }

                    Button(
                        onClick = { viewModel.onExchangeChange("BYBIT") },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isBybitSelected) Color(0xFF1976D2) else Color.White,
                            contentColor = if (isBybitSelected) Color.White else Color.Black
                        )
                    ) {
                        Text("BYBIT")
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text("선택된 거래소: ${uiState.exchange}", color = Color.Black)

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = uiState.entryPrice,
                    onValueChange = viewModel::onEntryPriceChange,
                    label = { Text("진입가") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = uiState.markPrice,
                    onValueChange = viewModel::onMarkPriceChange,
                    label = { Text("현재가 (Mark Price)") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )

                Spacer(modifier = Modifier.height(6.dp))

                if (uiState.isMarkPriceLoading) {
                    Text("현재가 불러오는 중...", color = Color.Gray)
                } else if (uiState.markPrice.isNotBlank()) {
                    Text("자동 업데이트 완료", color = Color.Gray)
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text("수량 입력 단위", color = Color.Black)

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    val isUsdtSelected = uiState.quantityInputType == QuantityInputType.USDT
                    val isBtcSelected = uiState.quantityInputType == QuantityInputType.BTC
                    val isKrwSelected = uiState.quantityInputType == QuantityInputType.KRW

                    Button(
                        onClick = { viewModel.onQuantityInputTypeChange(QuantityInputType.USDT) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isUsdtSelected) Color(0xFF1976D2) else Color.White,
                            contentColor = if (isUsdtSelected) Color.White else Color.Black
                        )
                    ) {
                        Text("USDT")
                    }

                    Button(
                        onClick = { viewModel.onQuantityInputTypeChange(QuantityInputType.BTC) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isBtcSelected) Color(0xFF1976D2) else Color.White,
                            contentColor = if (isBtcSelected) Color.White else Color.Black
                        )
                    ) {
                        Text("BTC")
                    }

                    Button(
                        onClick = { viewModel.onQuantityInputTypeChange(QuantityInputType.KRW) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isKrwSelected) Color(0xFF1976D2) else Color.White,
                            contentColor = if (isKrwSelected) Color.White else Color.Black
                        )
                    ) {
                        Text("원")
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = uiState.quantityInput,
                    onValueChange = viewModel::onQuantityChange,
                    label = {
                        Text(
                            when (uiState.quantityInputType) {
                                QuantityInputType.USDT -> "수량 (USDT)"
                                QuantityInputType.BTC -> "수량 (BTC)"
                                QuantityInputType.KRW -> "수량 (원)"
                            }
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = uiState.leverage,
                    onValueChange = viewModel::onLeverageChange,
                    label = { Text("레버리지") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = uiState.takeProfitPrice,
                    onValueChange = viewModel::onTakeProfitPriceChange,
                    label = { Text("익절가 (선택)") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = uiState.stopLossPrice,
                    onValueChange = viewModel::onStopLossPriceChange,
                    label = { Text("손절가 (선택)") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        viewModel.save(
                            positionId = positionId,
                            onSuccess = onSaved
                        )
                    },
                    enabled = !uiState.isSaving,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (uiState.isSaving) "저장 중..." else "저장")
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("뒤로가기")
                    }

                    OutlinedButton(
                        onClick = onNavigateHome,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("홈")
                    }
                }
            }
        }
    }
}