package com.marginguard.domain.usecase

import javax.inject.Inject
import com.marginguard.domain.model.Position

class ValidateScenarioAlertInputUseCase @Inject constructor() {
    operator fun invoke(
        symbol: String,
        triggerPriceInput: String,
        title: String,
        actionPercentInput: String
    ): String? {
        if (symbol.isBlank()) return "심볼을 입력하세요."
        val triggerPrice = triggerPriceInput.toDoubleOrNull()
        if (triggerPrice == null || triggerPrice <= 0.0) return "유효한 트리거 가격을 입력하세요."
        if (title.isBlank()) return "알림 제목을 입력하세요."
        if (actionPercentInput.isNotBlank()) {
            val percent = actionPercentInput.toIntOrNull()
            if (percent == null || percent !in 1..100) return "비율은 1~100 사이로 입력하세요."
        }
        return null
    }
}
