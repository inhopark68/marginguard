package com.marginguard.presentation.strategy

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StrategyRoute(
    viewModel: StrategyViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val balanceLines = remember { mutableStateListOf<String>() }

    Scaffold(
        containerColor = Color.White,
        topBar = {
            TopAppBar(
                title = { Text("BTCC 테스트") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = uiState.symbol,
                onValueChange = viewModel::onSymbolChanged,
                label = { Text("심볼 (예: BTCUSDT)") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = { viewModel.refreshCurrentPrice() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (uiState.isPriceRefreshing) "조회 중..." else "현재가 조회")
            }

            Text("현재가: ${uiState.currentPriceText.ifBlank { "-" }}")

            Button(
                onClick = {
                    viewModel.loadBalances { lines ->
                        balanceLines.clear()
                        balanceLines.addAll(lines)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("잔액 조회")
            }

            if (balanceLines.isNotEmpty()) {
                Text("잔액")
                balanceLines.forEach { line ->
                    Text(line)
                }
            }

            uiState.errorMessage?.let {
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = it)
            }
        }
    }
}