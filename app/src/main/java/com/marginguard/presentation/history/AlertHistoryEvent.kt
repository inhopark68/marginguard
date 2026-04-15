package com.marginguard.presentation.history

sealed interface AlertHistoryEvent {
    data object ErrorMessageConsumed : AlertHistoryEvent
}
