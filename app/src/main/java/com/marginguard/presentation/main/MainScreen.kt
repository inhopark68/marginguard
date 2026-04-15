package com.marginguard.presentation.main

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.marginguard.presentation.history.AlertHistoryItemUiModel

@Composable
fun MainScreen(
    uiState: MainUiState,
    onNavigateToStrategy: () -> Unit,
    onNavigateToHistory: () -> Unit
) {
    if (uiState.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { AvailableMarginCard(uiState.availableMarginText, uiState.totalAssetText, uiState.usedMarginText, uiState.bonusBalanceText) }
        item { SurvivalCard(uiState.survivalScore, uiState.survivalLevel, uiState.survivalMessage, uiState.bufferPercentText) }
        item { StrategySummaryCard(uiState.activeStrategyCount, onNavigateToStrategy) }
        item { RecentAlertsCard(uiState.recentAlerts, onNavigateToHistory) }
        items(uiState.positions, key = { it.id }) { position ->
            PositionCard(position)
        }
    }
}

@Composable
fun AvailableMarginCard(
    availableMargin: String,
    totalAsset: String,
    usedMargin: String,
    bonusBalance: String
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("가용 마진", style = MaterialTheme.typography.labelMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(availableMargin, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(12.dp))
            Text("총 자산: $totalAsset")
            Text("사용 중 증거금: $usedMargin")
            Text("체험금: $bonusBalance")
        }
    }
}

@Composable
fun SurvivalCard(score: Int, level: com.marginguard.domain.model.SurvivalRiskLevel, message: String, bufferText: String) {
    val color = level.toColor()
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("생존 지수", style = MaterialTheme.typography.labelMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("$score", style = MaterialTheme.typography.headlineMedium)
                Text(level.name, color = color)
            }
            Spacer(modifier = Modifier.height(12.dp))
            SurvivalBatteryContainer(score = score, color = color)
            Spacer(modifier = Modifier.height(12.dp))
            Text(message)
            Spacer(modifier = Modifier.height(4.dp))
            Text(bufferText)
        }
    }
}

@Composable
fun SurvivalBatteryContainer(score: Int, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.weight(1f)) {
            SurvivalBatteryBar(score = score, color = color)
        }
        Spacer(modifier = Modifier.width(4.dp))
        Box(
            modifier = Modifier
                .width(6.dp)
                .height(10.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(color)
        )
    }
}

@Composable
fun SurvivalBatteryBar(score: Int, color: Color) {
    val animatedProgress by animateFloatAsState(
        targetValue = (score / 100f).coerceIn(0f, 1f),
        label = "survival_progress"
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(18.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Color.DarkGray.copy(alpha = 0.2f))
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(animatedProgress)
                .background(color)
        )
    }
}

@Composable
fun StrategySummaryCard(activeCount: Int, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("활성 전략", style = MaterialTheme.typography.labelMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text("$activeCount 개", style = MaterialTheme.typography.headlineSmall)
        }
    }
}

@Composable
fun RecentAlertsCard(alerts: List<AlertHistoryItemUiModel>, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("최근 알림", style = MaterialTheme.typography.labelMedium)
            Spacer(modifier = Modifier.height(8.dp))
            if (alerts.isEmpty()) {
                Text("최근 알림 없음")
            } else {
                alerts.forEach {
                    Text("${it.symbol} • ${it.userActionText}")
                }
            }
        }
    }
}

@Composable
fun PositionCard(position: PositionUiModel) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("${position.symbol} / ${position.side}", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text("현재가: ${position.markPrice}")
            Text("진입가: ${position.entryPrice}")
            Text("PnL: ${position.pnlText}")
            Text("상태: ${position.riskLabel}")
        }
    }
}
