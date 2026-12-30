package com.tracecraft.app.presentation.calculator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tracecraft.app.domain.model.RainwaterCalculation
import com.tracecraft.app.domain.usecase.CalculateRainwaterUseCase
import com.tracecraft.app.domain.usecase.SaveCalculationUseCase
import java.io.IOException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CalculatorUiState(
    val roofAreaInput: String = "",
    val rainfallInput: String = "",
    val isSaving: Boolean = false,
    val result: RainwaterCalculation? = null,
    val errorMessage: String? = null,
)

class CalculatorViewModel(
    private val calculateRainwater: CalculateRainwaterUseCase,
    private val saveCalculation: SaveCalculationUseCase,
) : ViewModel() {
    private val mutableUiState = MutableStateFlow(CalculatorUiState())
    val uiState = mutableUiState.asStateFlow()

    fun onRoofAreaChanged(value: String) {
        mutableUiState.update {
            it.copy(roofAreaInput = value, result = null, errorMessage = null)
        }
    }

    fun onRainfallChanged(value: String) {
        mutableUiState.update {
            it.copy(rainfallInput = value, result = null, errorMessage = null)
        }
    }

    fun calculate() {
        val current = mutableUiState.value
        val roofArea = current.roofAreaInput.toDoubleOrNull()
        val rainfall = current.rainfallInput.toDoubleOrNull()
        if (roofArea == null || !roofArea.isFinite() || roofArea <= 0.0) {
            mutableUiState.update { it.copy(errorMessage = "Enter a roof area greater than zero.") }
            return
        }
        if (rainfall == null || !rainfall.isFinite() || rainfall <= 0.0) {
            mutableUiState.update { it.copy(errorMessage = "Enter rainfall greater than zero.") }
            return
        }

        viewModelScope.launch {
            mutableUiState.update { it.copy(isSaving = true, errorMessage = null, result = null) }
            try {
                val calculation = calculateRainwater(roofArea, rainfall)
                saveCalculation(calculation)
                mutableUiState.update { it.copy(isSaving = false, result = calculation) }
            } catch (exception: IOException) {
                mutableUiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage = exception.message ?: "The calculation could not be saved.",
                    )
                }
            }
        }
    }
}
