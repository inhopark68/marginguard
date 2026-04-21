package com.marginguard.presentation.positionlist

sealed interface PositionListEvent {
    data object Refresh : PositionListEvent
    data object ErrorMessageShown : PositionListEvent
    data object SuccessMessageShown : PositionListEvent
    data class DeleteClicked(val positionId: Long) : PositionListEvent
    data class SavedMessageReceived(val isEditMode: Boolean) : PositionListEvent
    data class QuantityUnitChanged(val unit: PositionQuantityDisplayUnit) : PositionListEvent
}