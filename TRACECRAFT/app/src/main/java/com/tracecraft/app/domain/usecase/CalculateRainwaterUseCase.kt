package com.tracecraft.app.domain.usecase

import com.tracecraft.app.domain.model.RainwaterCalculation
import java.util.UUID

class CalculateRainwaterUseCase {
    operator fun invoke(
        roofAreaSquareMeters: Double,
        rainfallMillimeters: Double,
    ): RainwaterCalculation {
        require(roofAreaSquareMeters.isFinite() && roofAreaSquareMeters > 0.0)
        require(rainfallMillimeters.isFinite() && rainfallMillimeters > 0.0)

        val runoffCoefficient = 0.8
        return RainwaterCalculation(
            id = UUID.randomUUID().toString(),
            createdAtMillis = System.currentTimeMillis(),
            roofAreaSquareMeters = roofAreaSquareMeters,
            rainfallMillimeters = rainfallMillimeters,
            runoffCoefficient = runoffCoefficient,
            harvestableLiters = roofAreaSquareMeters * rainfallMillimeters * runoffCoefficient,
        )
    }
}
