package com.tracecraft.app.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tracecraft.app.domain.model.RainwaterCalculation
import com.tracecraft.app.domain.usecase.ObserveCalculationsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DashboardUiState(
    val calculationCount: Int = 0,
    val totalHarvestableLiters: Double = 0.0,
    val recentCalculations: List<RainwaterCalculation> = emptyList(),
)

class DashboardViewModel(
    observeCalculations: ObserveCalculationsUseCase,
) : ViewModel() {
    private val mutableUiState = MutableStateFlow(DashboardUiState())
    val uiState = mutableUiState.asStateFlow()

    init {
        viewModelScope.launch {
            observeCalculations().collect { calculations ->
                mutableUiState.value = DashboardUiState(
                    calculationCount = calculations.size,
                    totalHarvestableLiters = calculations.sumOf { it.harvestableLiters },
                    recentCalculations = calculations.take(3),
                )
            }
        }
    }
}
