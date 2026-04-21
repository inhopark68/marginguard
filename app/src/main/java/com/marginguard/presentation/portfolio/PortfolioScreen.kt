package com.marginguard.presentation.portfolio

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.marginguard.presentation.common.ScreenHeader

@Composable
fun PortfolioScreen(
    uiState: PortfolioUiState,
    onEvent: (PortfolioEvent) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigateHome: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ScreenHeader(
            title = "포트폴리오 설정",
            onNavigateBack = onNavigateBack,
            onNavigateHome = onNavigateHome
        )

        Text(
            text = "생존지수 계산에 사용할 계정 자산과 마진 정보를 입력하세요.",
            style = MaterialTheme.typography.bodyMedium
        )

        if (uiState.errorMessage != null) {
            Text(
                text = uiState.errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        OutlinedTextField(
            value = uiState.totalAssetInput,
            onValueChange = { onEvent(PortfolioEvent.TotalAssetChanged(it)) },
            label = { Text("총 자산") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true
        )

        OutlinedTextField(
            value = uiState.availableMarginInput,
            onValueChange = { onEvent(PortfolioEvent.AvailableMarginChanged(it)) },
            label = { Text("가용 마진") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true
        )

        OutlinedTextField(
            value = uiState.usedMarginInput,
            onValueChange = { onEvent(PortfolioEvent.UsedMarginChanged(it)) },
            label = { Text("사용 마진") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true
        )

        OutlinedTextField(
            value = uiState.bonusBalanceInput,
            onValueChange = { onEvent(PortfolioEvent.BonusBalanceChanged(it)) },
            label = { Text("보너스 잔고") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true
        )

        Button(
            onClick = { onEvent(PortfolioEvent.SaveClicked) },
            modifier = Modifier.fillMaxWidth(),
            enabled = !uiState.isSaving && !uiState.isLoading
        ) {
            Text(if (uiState.isSaving) "저장 중..." else "저장")
        }
    }
}