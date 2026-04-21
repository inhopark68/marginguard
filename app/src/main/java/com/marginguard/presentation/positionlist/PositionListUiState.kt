package com.marginguard.presentation.positionlist

enum class PositionQuantityDisplayUnit {
    USDT, BTC, KRW
}

data class PositionListUiState(
    val isLoading: Boolean = false,
    val items: List<PositionListItemUiModel> = emptyList(),
    val errorMessage: String? = null,
    val successMessage: String? = null,
    val quantityDisplayUnit: PositionQuantityDisplayUnit = PositionQuantityDisplayUnit.BTC,
    val totalAssetUsdt: Double = 0.0,
    val totalAssetKrw: Double = 0.0,
    val totalAssetBtc: Double = 0.0
)