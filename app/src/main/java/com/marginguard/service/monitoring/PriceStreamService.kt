package com.marginguard.service.monitoring

import kotlinx.coroutines.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PriceStreamService @Inject constructor() {

    private var job: Job? = null
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun startPriceStream() {
        if (job != null) return

        job = scope.launch {
            while (isActive) {
                // TODO: 실제 가격 가져오기
                delay(1000)
            }
        }
    }

    fun stop() {
        job?.cancel()
        job = null
    }
}