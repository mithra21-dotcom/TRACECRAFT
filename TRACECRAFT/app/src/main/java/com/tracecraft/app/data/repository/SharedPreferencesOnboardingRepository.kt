package com.tracecraft.app.data.repository

import android.content.Context
import com.tracecraft.app.domain.repository.OnboardingRepository
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SharedPreferencesOnboardingRepository(context: Context) : OnboardingRepository {
    private val preferences =
        context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    override fun hasCompletedOnboarding(): Boolean =
        preferences.getBoolean(ONBOARDING_COMPLETED_KEY, false)

    override suspend fun markOnboardingCompleted() {
        withContext(Dispatchers.IO) {
            if (!preferences.edit().putBoolean(ONBOARDING_COMPLETED_KEY, true).commit()) {
                throw IOException("Could not save onboarding progress.")
            }
        }
    }

    private companion object {
        const val PREFERENCES_NAME = "tracecraft_preferences"
        const val ONBOARDING_COMPLETED_KEY = "onboarding_completed"
    }
}
