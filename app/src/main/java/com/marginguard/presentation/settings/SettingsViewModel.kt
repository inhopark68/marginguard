package com.marginguard.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.marginguard.domain.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            settingsRepository.observeSettings().collect { settings ->
                _uiState.value = SettingsUiState.from(settings).copy(
                    saveMessage = _uiState.value.saveMessage,
                    errorMessage = _uiState.value.errorMessage,
                    isSaving = false
                )
            }
        }
    }

    fun updateCautionThreshold(value: String) {
        _uiState.value = _uiState.value.copy(cautionThresholdText = value, saveMessage = null, errorMessage = null)
    }

    fun updateDangerThreshold(value: String) {
        _uiState.value = _uiState.value.copy(dangerThresholdText = value, saveMessage = null, errorMessage = null)
    }

    fun updateCriticalThreshold(value: String) {
        _uiState.value = _uiState.value.copy(criticalThresholdText = value, saveMessage = null, errorMessage = null)
    }

    fun updateAlertCooldown(value: String) {
        _uiState.value = _uiState.value.copy(alertCooldownMinutesText = value, saveMessage = null, errorMessage = null)
    }

    fun updateDefaultSnooze(value: String) {
        _uiState.value = _uiState.value.copy(defaultSnoozeMinutesText = value, saveMessage = null, errorMessage = null)
    }

    fun saveSettings() {
        val caution = _uiState.value.cautionThresholdText.toIntOrNull()
        val danger = _uiState.value.dangerThresholdText.toIntOrNull()
        val critical = _uiState.value.criticalThresholdText.toIntOrNull()
        val cooldown = _uiState.value.alertCooldownMinutesText.toIntOrNull()
        val snooze = _uiState.value.defaultSnoozeMinutesText.toIntOrNull()

        if (caution == null || danger == null || critical == null || cooldown == null || snooze == null) {
            _uiState.value = _uiState.value.copy(errorMessage = "모든 항목을 숫자로 입력해 주세요.", saveMessage = null)
            return
        }
        if (!(caution in 0..100 && danger in 0..100 && critical in 0..100)) {
            _uiState.value = _uiState.value.copy(errorMessage = "생존지수 임계값은 0~100 사이여야 합니다.", saveMessage = null)
            return
        }
        if (!(caution >= danger && danger >= critical)) {
            _uiState.value = _uiState.value.copy(errorMessage = "임계값은 경계 ≥ 위험 ≥ 비상 순서여야 합니다.", saveMessage = null)
            return
        }
        if (cooldown <= 0 || snooze <= 0) {
            _uiState.value = _uiState.value.copy(errorMessage = "분 단위 값은 1 이상이어야 합니다.", saveMessage = null)
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isSaving = true, errorMessage = null, saveMessage = null)
            runCatching {
                settingsRepository.updateSurvivalThresholds(caution, danger, critical)
                settingsRepository.updateSurvivalAlertCooldownMinutes(cooldown)
                settingsRepository.updateDefaultSnoozeMinutes(snooze)
            }.onSuccess {
                _uiState.value = _uiState.value.copy(isSaving = false, saveMessage = "설정을 저장했습니다.")
            }.onFailure {
                _uiState.value = _uiState.value.copy(isSaving = false, errorMessage = it.message ?: "설정 저장에 실패했습니다.")
            }
        }
    }
}
