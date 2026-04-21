package com.marginguard.service.monitoring

import com.marginguard.domain.engine.SurvivalRiskAlertEngine
import com.marginguard.domain.repository.PortfolioRepository
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

@Singleton
class SurvivalMonitoringCoordinator @Inject constructor(
    private val portfolioRepository: PortfolioRepository,
    private val survivalRiskAlertEngine: SurvivalRiskAlertEngine
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var started = false

    fun start() {
        if (started) return
        started = true

        scope.launch {
            combine(
                portfolioRepository.observePortfolio(),
                portfolioRepository.observePositions()
            ) { portfolio, positions ->
                portfolio to positions
            }.collect { (portfolio, positions) ->
                if (portfolio != null) {
                    survivalRiskAlertEngine.evaluate(portfolio, positions)
                }
            }
        }
    }
}
