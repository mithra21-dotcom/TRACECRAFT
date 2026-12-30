package com.tracecraft.app.domain.usecase

import com.tracecraft.app.domain.model.RainwaterCalculation
import com.tracecraft.app.domain.repository.RainwaterRepository

class SaveCalculationUseCase(
    private val repository: RainwaterRepository,
) {
    suspend operator fun invoke(calculation: RainwaterCalculation) {
        repository.saveCalculation(calculation)
    }
}
