package com.marginguard.presentation.strategylist

data class StrategyListItemUiModel(
    val id: Long,
    val title: String,
    val symbol: String,
    val triggerTypeText: String,
    val triggerPriceText: String,
    val isActiveText: String
)