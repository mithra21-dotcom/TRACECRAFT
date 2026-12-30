package com.tracecraft.app.domain.repository

import com.tracecraft.app.domain.model.RainwaterCalculation
import kotlinx.coroutines.flow.Flow

interface RainwaterRepository {
    fun observeCalculations(): Flow<List<RainwaterCalculation>>

    suspend fun saveCalculation(calculation: RainwaterCalculation)
}
