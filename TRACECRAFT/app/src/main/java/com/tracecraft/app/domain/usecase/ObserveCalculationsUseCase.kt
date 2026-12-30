package com.tracecraft.app.domain.usecase

import com.tracecraft.app.domain.repository.RainwaterRepository

class ObserveCalculationsUseCase(
    private val repository: RainwaterRepository,
) {
    operator fun invoke() = repository.observeCalculations()
}
