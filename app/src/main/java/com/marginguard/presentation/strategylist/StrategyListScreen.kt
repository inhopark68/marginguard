package com.marginguard.presentation.strategylist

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StrategyListScreen(
    uiState: StrategyListUiState,
    onEvent: (StrategyListEvent) -> Unit,
    onAddClick: () -> Unit,
    onItemClick: (Long) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    var pendingDeleteId by remember { mutableLongStateOf(-1L) }

    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let {
            snackbarHostState.showSnackbar(it)
            onEvent(StrategyListEvent.ErrorMessageConsumed)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(Icons.Default.Add, contentDescription = "전략 추가")
            }
        }
    ) { padding ->
        when {
            uiState.isLoading -> {
                Column(modifier = Modifier.fillMaxSize().padding(padding), verticalArrangement = Arrangement.Center) {
                    CircularProgressIndicator(modifier = Modifier.padding(16.dp))
                }
            }

            uiState.items.isEmpty() -> {
                Column(
                    modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("저장된 전략이 없습니다.", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("우측 하단 + 버튼으로 첫 전략을 추가하세요.")
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.items, key = { it.id }) { item ->
                        Card(modifier = Modifier.fillMaxWidth().clickable { onItemClick(item.id) }) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Text(item.symbol, style = MaterialTheme.typography.titleMedium)
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(item.triggerSummary)
                                    }
                                    Row {
                                        Switch(
                                            checked = item.isActive,
                                            onCheckedChange = { checked ->
                                                onEvent(StrategyListEvent.ToggleActive(item.id, checked))
                                            }
                                        )
                                        IconButton(onClick = { pendingDeleteId = item.id }) {
                                            Icon(Icons.Default.Delete, contentDescription = "삭제")
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(item.actionSummary)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(item.repeatSummary)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = if (item.isActive) "현재 활성화됨" else "현재 비활성화됨",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (pendingDeleteId > 0L) {
        AlertDialog(
            onDismissRequest = { pendingDeleteId = -1L },
            confirmButton = {
                TextButton(onClick = {
                    onEvent(StrategyListEvent.DeleteClicked(pendingDeleteId))
                    pendingDeleteId = -1L
                }) { Text("삭제") }
            },
            dismissButton = {
                TextButton(onClick = { pendingDeleteId = -1L }) { Text("취소") }
            },
            title = { Text("전략 삭제") },
            text = { Text("이 전략을 삭제하시겠습니까?") }
        )
    }
}
