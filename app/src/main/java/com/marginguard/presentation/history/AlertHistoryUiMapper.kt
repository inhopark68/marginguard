package com.marginguard.presentation.history

import com.marginguard.domain.model.AlertHistory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun AlertHistory.toUiModel(): AlertHistoryItemUiModel =
    AlertHistoryItemUiModel(
        id = id,
        symbol = symbol,
        triggeredAtText = triggeredAt.toDisplayDateTime(),
        triggeredPriceText = "트리거 가격: %.2f".format(triggeredPrice),
        userActionText = userAction.toDisplayActionText(),
        scenarioLabel = scenarioTitle ?: "전략 #$scenarioId"
    )

private fun Long.toDisplayDateTime(): String {
    val formatter = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
    return formatter.format(Date(this))
}

private fun String?.toDisplayActionText(): String = when (this) {
    "DONE" -> "액션: 완료"
    "IGNORED" -> "액션: 무시"
    "SNOOZED" -> "액션: 다시 알림"
    null -> "액션: 미응답"
    else -> "액션: $this"
}
