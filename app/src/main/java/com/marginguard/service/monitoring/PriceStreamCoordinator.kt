package com.marginguard.service.monitoring

import com.marginguard.domain.repository.PortfolioRepository
import com.marginguard.domain.repository.PriceRepository
import com.marginguard.domain.usecase.alert.EvaluateAlertsUseCase
import com.marginguard.domain.usecase.price.UpdateMarkPriceUseCase
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

@Singleton
class PriceStreamCoordinator @Inject constructor(
    private val portfolioRepository: PortfolioRepository,
    private val priceRepository: PriceRepository,
    private val updateMarkPriceUseCase: UpdateMarkPriceUseCase,
    private val evaluateAlertsUseCase: EvaluateAlertsUseCase
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var started = false

    fun start() {
        if (started) return
        started = true

        observeSymbols()
        observePriceTicks()
    }

    private fun observeSymbols() {
        scope.launch {
            portfolioRepository.observePositions()
                .map { positions ->
                    positions.map { it.symbol.trim().uppercase() }
                        .filter { it.isNotBlank() }
                        .distinct()
                        .sorted()
                }
                .distinctUntilChanged()
                .collect { symbols ->
                    if (symbols.isEmpty()) {
                        priceRepository.stop()
                    } else {
                        priceRepository.startPriceStream(symbols)
                    }
                }
        }
    }

    private fun observePriceTicks() {
        scope.launch {
            priceRepository.observePriceTicks().collect { tick ->
                updateMarkPriceUseCase(
                    symbol = tick.symbol,
                    markPrice = tick.price
                )

                evaluateAlertsUseCase(
                    symbol = tick.symbol,
                    currentPrice = tick.price
                )
            }
        }
    }
}