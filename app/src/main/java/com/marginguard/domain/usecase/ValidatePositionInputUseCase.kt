package com.marginguard.domain.usecase

import javax.inject.Inject

class ValidatePositionInputUseCase @Inject constructor() {

    operator fun invoke(
        symbol: String,
        entryPriceInput: String,
        markPriceInput: String,
        quantityInput: String,
        leverageInput: String,
        marginUsedInput: String
    ): String? {
        if (symbol.isBlank()) return "심볼을 입력하세요."
        if (entryPriceInput.toDoubleOrNull() == null) return "진입가 오류"
        if (markPriceInput.toDoubleOrNull() == null) return "현재가 오류"
        if (quantityInput.toDoubleOrNull() == null) return "수량 오류"
        if (leverageInput.toIntOrNull() == null) return "레버리지 오류"
        if (marginUsedInput.toDoubleOrNull() == null) return "증거금 오류"
        return null
    }
}