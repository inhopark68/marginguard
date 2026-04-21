package com.marginguard.domain.usecase.alert

import com.marginguard.domain.model.AlertHistory
import com.marginguard.domain.model.ScenarioAlert
import com.marginguard.domain.repository.AlertRepository
import javax.inject.Inject

class RecordAlertHistoryUseCase @Inject constructor(
    private val alertRepository: AlertRepository
) {
    suspend operator fun invoke(
        alert: ScenarioAlert,
        currentPrice: Double
    ): Long {
        return alertRepository.insertHistory(
            AlertHistory(
                id = 0L,
                scenarioId = alert.id,
                symbol = alert.symbol,
                triggeredPrice = currentPrice,
                triggeredAt = System.currentTimeMillis(),
                userAction = null,
                actionRecordedAt = null,
                scenarioTitle = alert.title
            )
        )
    }
}