package com.marginguard.domain.engine

import com.marginguard.domain.model.SurvivalStatusSnapshot
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SurvivalStatusStore @Inject constructor() {
    private var latestSnapshot: SurvivalStatusSnapshot? = null
    fun get(): SurvivalStatusSnapshot? = latestSnapshot
    fun update(snapshot: SurvivalStatusSnapshot) { latestSnapshot = snapshot }
    fun clear() { latestSnapshot = null }
}
