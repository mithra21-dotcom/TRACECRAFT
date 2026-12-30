package com.tracecraft.app.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.tracecraft.app.domain.repository.OnboardingRepository
import com.tracecraft.app.presentation.onboarding.OnboardingViewModel

class TraceCraftViewModelFactory(
    private val onboardingRepository: OnboardingRepository,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass == OnboardingViewModel::class.java) {
            return modelClass.cast(OnboardingViewModel(onboardingRepository))
        }
        throw IllegalArgumentException("Unsupported ViewModel: ${modelClass.name}")
    }
}
