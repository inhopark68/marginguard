package com.marginguard.domain.usecase

import com.marginguard.domain.model.ActionType
import com.marginguard.domain.model.ScenarioAlert
import javax.inject.Inject
import com.marginguard.domain.model.Position

class BuildActionGuideUseCase @Inject constructor() {
    operator fun invoke(alert: ScenarioAlert): String {
        val actionText = when (alert.actionType) {
            ActionType.TAKE_PROFIT -> "${alert.actionPercent ?: 30}% 익절 후 본절 SL 검토"
            ActionType.REDUCE_POSITION -> "${alert.actionPercent ?: 30}% 비중 축소 권장"
            ActionType.SET_BREAKEVEN_SL -> "본절가로 손절선 상향 권장"
            ActionType.CLOSE_POSITION -> "포지션 정리 검토"
            ActionType.HOLD -> "추가 행동 없이 유지"
        }

        return if (alert.message.isBlank()) {
            actionText
        } else {
            "${alert.message}\n$actionText"
        }
    }
}