package com.tracecraft.app.domain.model

data class RainwaterCalculation(
    val id: String,
    val createdAtMillis: Long,
    val roofAreaSquareMeters: Double,
    val rainfallMillimeters: Double,
    val runoffCoefficient: Double,
    val harvestableLiters: Double,
)
