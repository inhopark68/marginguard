package com.marginguard.domain.engine

import com.marginguard.domain.model.Portfolio
import com.marginguard.domain.model.Position
import com.marginguard.domain.model.SurvivalRiskLevel
import com.marginguard.domain.model.SurvivalStatusSnapshot
import com.marginguard.domain.notification.SurvivalRiskNotifier
import com.marginguard.domain.usecase.BuildSurvivalWarningMessageUseCase
import com.marginguard.domain.usecase.CalculateSurvivalScoreUseCase
import com.marginguard.domain.usecase.DetectRiskLevelDropUseCase
import com.marginguard.domain.usecase.ShouldNotifySurvivalRiskUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SurvivalRiskAlertEngine @Inject constructor(
    private val calculateSurvivalScoreUseCase: CalculateSurvivalScoreUseCase,
    private val detectRiskLevelDropUseCase: DetectRiskLevelDropUseCase,
    private val shouldNotifySurvivalRiskUseCase: ShouldNotifySurvivalRiskUseCase,
    private val buildSurvivalWarningMessageUseCase: BuildSurvivalWarningMessageUseCase,
    private val survivalRiskNotifier: SurvivalRiskNotifier,
    private val survivalStatusStore: SurvivalStatusStore
) {
    private val scope = CoroutineScope(Dispatchers.Default)

    fun evaluate(portfolio: Portfolio, positions: List<Position>) {
        scope.launch {
            val result = calculateSurvivalScoreUseCase(portfolio, positions)
            val currentSnapshot = SurvivalStatusSnapshot(
                score = result.score,
                level = result.level,
                bufferPercent = result.bufferPercent
            )
            val previousSnapshot = survivalStatusStore.get()
            val levelDropped = detectRiskLevelDropUseCase(previousSnapshot, currentSnapshot)
            val shouldNotify = shouldNotifySurvivalRiskUseCase(
                previous = previousSnapshot,
                current = currentSnapshot,
                now = currentSnapshot.checkedAt
            )
            if (levelDropped && shouldNotify) {
                val title = when (result.level) {
                    SurvivalRiskLevel.CAUTION -> "생존 지수 경계 진입"
                    SurvivalRiskLevel.DANGER -> "생존 지수 위험 구간"
                    SurvivalRiskLevel.CRITICAL -> "생존 지수 비상 경고"
                    SurvivalRiskLevel.SAFE -> "생존 지수 업데이트"
                }
                val message = buildSurvivalWarningMessageUseCase(result, positions)
                survivalRiskNotifier.showRiskAlert(title, message, result.level.name)
                shouldNotifySurvivalRiskUseCase.markNotified(currentSnapshot.checkedAt)
            }
            survivalStatusStore.update(currentSnapshot)
        }
    }
}
