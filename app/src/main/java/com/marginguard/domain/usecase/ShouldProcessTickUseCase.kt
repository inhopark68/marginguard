package com.marginguard.domain.usecase

import javax.inject.Inject
import javax.inject.Singleton
import com.marginguard.domain.model.Position

@Singleton
class ShouldProcessTickUseCase @Inject constructor() {
    companion object {
        private const val MIN_INTERVAL_MILLIS = 400L
    }

    private val lastProcessedAtMap = mutableMapOf<String, Long>()

    operator fun invoke(symbol: String, now: Long = System.currentTimeMillis()): Boolean {
        val last = lastProcessedAtMap[symbol]
        if (last != null && now - last < MIN_INTERVAL_MILLIS) return false
        lastProcessedAtMap[symbol] = now
        return true
    }
}
