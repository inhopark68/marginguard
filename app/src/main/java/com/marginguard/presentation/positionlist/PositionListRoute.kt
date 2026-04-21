package com.marginguard.presentation.positionlist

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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

private const val KRW_PER_USDT = 1350.0

private fun formatQuantity(
    quantityBtc: Double,
    entryPriceUsdt: Double,
    unit: PositionQuantityDisplayUnit
): String {
    return when (unit) {
        PositionQuantityDisplayUnit.BTC ->
            String.format("%.6f BTC", quantityBtc)

        PositionQuantityDisplayUnit.USDT ->
            String.format("%.2f USDT", quantityBtc * entryPriceUsdt)

        PositionQuantityDisplayUnit.KRW ->
            String.format("%,.0f 원", quantityBtc * entryPriceUsdt * KRW_PER_USDT)
    }
}

private fun formatTotalAsset(
    totalAssetUsdt: Double,
    totalAssetKrw: Double,
    totalAssetBtc: Double,
    unit: PositionQuantityDisplayUnit
): String {
    return when (unit) {
        PositionQuantityDisplayUnit.BTC ->
            String.format("%.6f BTC", totalAssetBtc)

        PositionQuantityDisplayUnit.USDT ->
            String.format("%.2f USDT", totalAssetUsdt)

        PositionQuantityDisplayUnit.KRW ->
            String.format("%,.0f 원", totalAssetKrw)
    }
}

@Composable
fun PositionListRoute(
    onNavigateBack: () -> Unit,
    onNavigateHome: () -> Unit,
    onNavigateToEditor: (Long?) -> Unit,
    onAddClick: () -> Unit,
    savedResultIsEditMode: Boolean? = null,
    onSavedResultConsumed: () -> Unit = {},
    viewModel: PositionListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    var deleteTargetId by remember { mutableStateOf<Long?>(null) }

    LaunchedEffect(savedResultIsEditMode) {
        savedResultIsEditMode?.let { isEditMode ->
            viewModel.onEvent(PositionListEvent.SavedMessageReceived(isEditMode))
            onSavedResultConsumed()
        }
    }

    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            viewModel.onEvent(PositionListEvent.ErrorMessageShown)
        }
    }

    LaunchedEffect(uiState.successMessage) {
        uiState.successMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            viewModel.onEvent(PositionListEvent.SuccessMessageShown)
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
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
                    .padding(16.dp)
            ) {
                Text("포지션 목록", color = Color.Black)

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onAddClick,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("포지션 추가")
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text("수량 표시 단위", color = Color.Black)

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    val selectedUnit = uiState.quantityDisplayUnit

                    Button(
                        onClick = {
                            viewModel.onEvent(
                                PositionListEvent.QuantityUnitChanged(
                                    PositionQuantityDisplayUnit.USDT
                                )
                            )
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedUnit == PositionQuantityDisplayUnit.USDT) {
                                Color(0xFF1976D2)
                            } else {
                                Color.White
                            },
                            contentColor = if (selectedUnit == PositionQuantityDisplayUnit.USDT) {
                                Color.White
                            } else {
                                Color.Black
                            }
                        )
                    ) {
                        Text("USDT")
                    }

                    Button(
                        onClick = {
                            viewModel.onEvent(
                                PositionListEvent.QuantityUnitChanged(
                                    PositionQuantityDisplayUnit.BTC
                                )
                            )
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedUnit == PositionQuantityDisplayUnit.BTC) {
                                Color(0xFF1976D2)
                            } else {
                                Color.White
                            },
                            contentColor = if (selectedUnit == PositionQuantityDisplayUnit.BTC) {
                                Color.White
                            } else {
                                Color.Black
                            }
                        )
                    ) {
                        Text("BTC")
                    }

                    Button(
                        onClick = {
                            viewModel.onEvent(
                                PositionListEvent.QuantityUnitChanged(
                                    PositionQuantityDisplayUnit.KRW
                                )
                            )
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedUnit == PositionQuantityDisplayUnit.KRW) {
                                Color(0xFF1976D2)
                            } else {
                                Color.White
                            },
                            contentColor = if (selectedUnit == PositionQuantityDisplayUnit.KRW) {
                                Color.White
                            } else {
                                Color.Black
                            }
                        )
                    ) {
                        Text("원")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("총 자산", color = Color.Black)

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = formatTotalAsset(
                                totalAssetUsdt = uiState.totalAssetUsdt,
                                totalAssetKrw = uiState.totalAssetKrw,
                                totalAssetBtc = uiState.totalAssetBtc,
                                unit = uiState.quantityDisplayUnit
                            ),
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = String.format("BTC 기준: %.6f BTC", uiState.totalAssetBtc),
                            color = Color.Gray
                        )

                        Text(
                            text = String.format("USDT 기준: %.2f USDT", uiState.totalAssetUsdt),
                            color = Color.Gray
                        )

                        Text(
                            text = String.format("원화 기준: %,.0f 원", uiState.totalAssetKrw),
                            color = Color.Gray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                when {
                    uiState.isLoading -> {
                        Text("로딩 중...", color = Color.Black)
                        Spacer(modifier = Modifier.height(12.dp))
                    }

                    uiState.items.isEmpty() -> {
                        Text("등록된 포지션이 없습니다.", color = Color.Gray)
                        Spacer(modifier = Modifier.height(12.dp))
                    }

                    else -> {
                        LazyColumn(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(uiState.items) { item ->
                                Card(
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(16.dp)
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable { onNavigateToEditor(item.id) }
                                        ) {
                                            Text(item.symbol, color = Color.Black)
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text("진입가: ${item.entryPrice}", color = Color.Black)
                                            Text(
                                                text = "수량: ${
                                                    formatQuantity(
                                                        quantityBtc = item.quantity,
                                                        entryPriceUsdt = item.entryPrice,
                                                        unit = uiState.quantityDisplayUnit
                                                    )
                                                }",
                                                color = Color.Black
                                            )
                                        }

                                        Spacer(modifier = Modifier.height(12.dp))

                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Button(
                                                onClick = { onNavigateToEditor(item.id) },
                                                modifier = Modifier.weight(1f)
                                            ) {
                                                Text("수정")
                                            }

                                            Button(
                                                onClick = { deleteTargetId = item.id },
                                                modifier = Modifier.weight(1f)
                                            ) {
                                                Text("삭제")
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = onNavigateBack,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("뒤로가기")
                    }

                    Button(
                        onClick = onNavigateHome,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("홈")
                    }
                }
            }
        }
    }

    if (deleteTargetId != null) {
        AlertDialog(
            onDismissRequest = { deleteTargetId = null },
            title = { Text("포지션 삭제") },
            text = { Text("정말 이 포지션을 삭제하시겠습니까?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.onEvent(
                            PositionListEvent.DeleteClicked(deleteTargetId!!)
                        )
                        deleteTargetId = null
                    }
                ) {
                    Text("삭제")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { deleteTargetId = null }
                ) {
                    Text("취소")
                }
            }
        )
    }
}