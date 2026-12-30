package com.tracecraft.app.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.tracecraft.app.domain.usecase.CalculateRainwaterUseCase
import com.tracecraft.app.domain.usecase.ObserveCalculationsUseCase
import com.tracecraft.app.domain.usecase.SaveCalculationUseCase
import com.tracecraft.app.presentation.calculator.CalculatorViewModel
import com.tracecraft.app.presentation.dashboard.DashboardViewModel
import com.tracecraft.app.presentation.history.HistoryViewModel

class TraceCraftViewModelFactory(
    private val observeCalculations: ObserveCalculationsUseCase,
    private val saveCalculation: SaveCalculationUseCase,
    private val calculateRainwater: CalculateRainwaterUseCase,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T = when (modelClass) {
        DashboardViewModel::class.java ->
            modelClass.cast(DashboardViewModel(observeCalculations))
        CalculatorViewModel::class.java ->
            modelClass.cast(CalculatorViewModel(calculateRainwater, saveCalculation))
        HistoryViewModel::class.java ->
            modelClass.cast(HistoryViewModel(observeCalculations))
        else -> throw IllegalArgumentException("Unsupported ViewModel: ${modelClass.name}")
    }
}
