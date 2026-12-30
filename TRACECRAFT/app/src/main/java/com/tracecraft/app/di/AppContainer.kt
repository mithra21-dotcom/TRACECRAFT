package com.tracecraft.app.di

import android.content.Context
import androidx.lifecycle.ViewModelProvider
import com.tracecraft.app.data.repository.SharedPreferencesRainwaterRepository
import com.tracecraft.app.domain.usecase.CalculateRainwaterUseCase
import com.tracecraft.app.domain.usecase.ObserveCalculationsUseCase
import com.tracecraft.app.domain.usecase.SaveCalculationUseCase

class AppContainer(context: Context) {
    private val repository = SharedPreferencesRainwaterRepository(context)
    private val observeCalculations = ObserveCalculationsUseCase(repository)
    private val saveCalculation = SaveCalculationUseCase(repository)
    private val calculateRainwater = CalculateRainwaterUseCase()

    val viewModelFactory: ViewModelProvider.Factory = TraceCraftViewModelFactory(
        observeCalculations = observeCalculations,
        saveCalculation = saveCalculation,
        calculateRainwater = calculateRainwater,
    )
}
