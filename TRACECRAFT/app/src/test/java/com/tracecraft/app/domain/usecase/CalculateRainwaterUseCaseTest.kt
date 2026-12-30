package com.tracecraft.app.domain.usecase

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class CalculateRainwaterUseCaseTest {
    private val calculateRainwater = CalculateRainwaterUseCase()

    @Test
    fun `calculates harvestable litres with collection factor`() {
        val result = calculateRainwater(100.0, 25.0)

        assertEquals(2_000.0, result.harvestableLiters, 0.0)
        assertEquals(0.8, result.runoffCoefficient, 0.0)
    }

    @Test
    fun `rejects non-positive roof area`() {
        assertThrows(IllegalArgumentException::class.java) {
            calculateRainwater(0.0, 25.0)
        }
    }
}
