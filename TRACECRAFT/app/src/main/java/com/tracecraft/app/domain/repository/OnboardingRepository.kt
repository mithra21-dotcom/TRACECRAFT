package com.tracecraft.app.domain.repository

interface OnboardingRepository {
    fun hasCompletedOnboarding(): Boolean

    suspend fun markOnboardingCompleted()
}
