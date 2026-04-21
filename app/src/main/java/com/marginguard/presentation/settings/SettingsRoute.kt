package com.marginguard.presentation.settings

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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun SettingsRoute(
    onNavigateBack: () -> Unit,
    onNavigateHome: () -> Unit,
    onNavigateBtcc: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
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
                    .padding(16.dp),
                verticalArrangement = Arrangement.Top
            ) {
                Text("설정", color = Color.Black)

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = uiState.cautionThresholdText,
                    onValueChange = viewModel::updateCautionThreshold,
                    label = { Text("주의 기준") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = uiState.dangerThresholdText,
                    onValueChange = viewModel::updateDangerThreshold,
                    label = { Text("위험 기준") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = uiState.criticalThresholdText,
                    onValueChange = viewModel::updateCriticalThreshold,
                    label = { Text("심각 기준") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = uiState.alertCooldownMinutesText,
                    onValueChange = viewModel::updateAlertCooldown,
                    label = { Text("알림 쿨다운 (분)") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = uiState.defaultSnoozeMinutesText,
                    onValueChange = viewModel::updateDefaultSnooze,
                    label = { Text("기본 스누즈 (분)") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = viewModel::saveSettings,
                    enabled = !uiState.isSaving,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (uiState.isSaving) "저장 중..." else "저장")
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = onNavigateBtcc,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("BTCC 연결")
                }

                Spacer(modifier = Modifier.height(12.dp))

                uiState.errorMessage?.let {
                    Text(it, color = Color.Red)
                    Spacer(modifier = Modifier.height(8.dp))
                }

                uiState.saveMessage?.let {
                    Text(it, color = Color.Blue)
                    Spacer(modifier = Modifier.height(8.dp))
                }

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
}