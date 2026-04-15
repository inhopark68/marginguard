package com.marginguard.domain.repository

interface PriceRepository {
    fun startPriceStream(symbols: List<String>)
    fun stop()
}
