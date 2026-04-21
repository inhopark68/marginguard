package com.marginguard.presentation.positioneditor

import com.marginguard.domain.model.MarketType
interface PositionEditorEvent {
    data class Initialize(val positionId: Long?) : PositionEditorEvent
    data class SymbolChanged(val value: String) : PositionEditorEvent
    data class SideChanged(val value: String) : PositionEditorEvent
    data class EntryPriceChanged(val value: String) : PositionEditorEvent
    data class MarkPriceChanged(val value: String) : PositionEditorEvent
    data class QuantityChanged(val value: String) : PositionEditorEvent
    data class LeverageChanged(val value: String) : PositionEditorEvent
    data class MarginUsedChanged(val value: String) : PositionEditorEvent
    data class TakeProfitChanged(val value: String) : PositionEditorEvent
    data class StopLossChanged(val value: String) : PositionEditorEvent
    data class ExchangeChanged(val value: String) : PositionEditorEvent
    data object SaveClicked : PositionEditorEvent
    data object SaveSuccessConsumed : PositionEditorEvent
    data class MarketTypeChanged(val marketType: MarketType) : PositionEditorEvent
    data object LoadSymbols : PositionEditorEvent
    data class SymbolSelected(val symbol: String) : PositionEditorEvent
}