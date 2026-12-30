package com.tracecraft.app.presentation.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tracecraft.app.domain.repository.OnboardingRepository
import java.io.IOException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class OnboardingUiState(
    val currentPage: Int = 0,
    val isCompleting: Boolean = false,
    val isComplete: Boolean = false,
    val errorMessage: String? = null,
)

class OnboardingViewModel(
    private val repository: OnboardingRepository,
) : ViewModel() {
    private val mutableUiState = MutableStateFlow(OnboardingUiState())
    val uiState = mutableUiState.asStateFlow()

    fun next(pageCount: Int) {
        val state = mutableUiState.value
        if (state.isCompleting || state.isComplete) return
        if (state.currentPage < pageCount - 1) {
            mutableUiState.update { it.copy(currentPage = it.currentPage + 1) }
        } else {
            complete()
        }
    }

    fun skip() {
        complete()
    }

    private fun complete() {
        if (mutableUiState.value.isCompleting || mutableUiState.value.isComplete) return
        mutableUiState.update { it.copy(isCompleting = true, errorMessage = null) }
        viewModelScope.launch {
            try {
                repository.markOnboardingCompleted()
                mutableUiState.update { it.copy(isCompleting = false, isComplete = true) }
            } catch (exception: IOException) {
                mutableUiState.update {
                    it.copy(
                        isCompleting = false,
                        errorMessage = exception.message ?: "Could not save your progress.",
                    )
                }
            }
        }
    }
}
