package com.tracecraft.app.presentation.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tracecraft.app.domain.model.RainwaterCalculation
import com.tracecraft.app.domain.usecase.ObserveCalculationsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HistoryUiState(
    val isLoading: Boolean = true,
    val calculations: List<RainwaterCalculation> = emptyList(),
)

class HistoryViewModel(
    observeCalculations: ObserveCalculationsUseCase,
) : ViewModel() {
    private val mutableUiState = MutableStateFlow(HistoryUiState())
    val uiState = mutableUiState.asStateFlow()

    init {
        viewModelScope.launch {
            observeCalculations().collect { calculations ->
                mutableUiState.value = HistoryUiState(
                    isLoading = false,
                    calculations = calculations,
                )
            }
        }
    }
}
