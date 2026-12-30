package com.tracecraft.app.di

import android.content.Context
import androidx.lifecycle.ViewModelProvider
import com.tracecraft.app.data.repository.SharedPreferencesOnboardingRepository
import com.tracecraft.app.domain.repository.OnboardingRepository

class AppContainer(context: Context) {
    val onboardingRepository: OnboardingRepository =
        SharedPreferencesOnboardingRepository(context)

    val viewModelFactory: ViewModelProvider.Factory =
        TraceCraftViewModelFactory(onboardingRepository)
}
