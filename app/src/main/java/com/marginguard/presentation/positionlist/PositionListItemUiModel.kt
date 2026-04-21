package com.marginguard.presentation.positionlist

data class PositionListItemUiModel(
    val id: Long,
    val symbol: String,
    val entryPrice: Double,
    val quantity: Double
)