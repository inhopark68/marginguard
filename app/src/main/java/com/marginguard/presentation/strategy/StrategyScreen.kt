package com.marginguard.presentation.strategy

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.marginguard.domain.model.ActionType
import com.marginguard.domain.model.AlertTriggerType

@Composable
fun StrategyScreen(
    uiState: StrategyUiState,
    onEvent: (StrategyFormEvent) -> Unit
) {
    if (uiState.isLoading) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }

    val snackbarHostState = remember { SnackbarHostState() }
    val screenTitle = if (uiState.isEditMode) "전략 수정" else "전략 설정"
    val saveButtonText = if (uiState.isEditMode) "변경 저장" else "전략 저장"
    val needsPercent = uiState.actionType == ActionType.TAKE_PROFIT || uiState.actionType == ActionType.REDUCE_POSITION

    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let { snackbarHostState.showSnackbar(it) }
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)
    ) {
        SnackbarHost(hostState = snackbarHostState)
        Text(screenTitle, style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = uiState.symbol,
            onValueChange = { onEvent(StrategyFormEvent.SymbolChanged(it)) },
            label = { Text("심볼") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))
        Text("트리거 방향", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = uiState.triggerType == AlertTriggerType.ABOVE,
                onClick = { onEvent(StrategyFormEvent.TriggerTypeChanged(AlertTriggerType.ABOVE)) },
                label = { Text(AlertTriggerType.ABOVE.toDisplayText()) }
            )
            FilterChip(
                selected = uiState.triggerType == AlertTriggerType.BELOW,
                onClick = { onEvent(StrategyFormEvent.TriggerTypeChanged(AlertTriggerType.BELOW)) },
                label = { Text(AlertTriggerType.BELOW.toDisplayText()) }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = uiState.triggerPriceInput,
            onValueChange = { onEvent(StrategyFormEvent.TriggerPriceChanged(it)) },
            label = { Text("트리거 가격") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = uiState.titleInput,
            onValueChange = { onEvent(StrategyFormEvent.TitleChanged(it)) },
            label = { Text("알림 제목") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = uiState.messageInput,
            onValueChange = { onEvent(StrategyFormEvent.MessageChanged(it)) },
            label = { Text("행동 메시지") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Spacer(modifier = Modifier.height(16.dp))
        Text("액션 타입", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            ActionType.entries.forEach { actionType ->
                FilterChip(
                    selected = uiState.actionType == actionType,
                    onClick = { onEvent(StrategyFormEvent.ActionTypeChanged(actionType)) },
                    label = { Text(actionType.toDisplayText()) }
                )
            }
        }

        if (needsPercent) {
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = uiState.actionPercentInput,
                onValueChange = { onEvent(StrategyFormEvent.ActionPercentChanged(it)) },
                label = { Text("액션 비율(%)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("반복 알림")
            Switch(
                checked = uiState.repeatEnabled,
                onCheckedChange = { onEvent(StrategyFormEvent.RepeatEnabledChanged(it)) }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = { onEvent(StrategyFormEvent.SaveClicked) },
            modifier = Modifier.fillMaxWidth(),
            enabled = !uiState.isSaving
        ) {
            if (uiState.isSaving) {
                CircularProgressIndicator()
            } else {
                Text(saveButtonText)
            }
        }
    }
}
