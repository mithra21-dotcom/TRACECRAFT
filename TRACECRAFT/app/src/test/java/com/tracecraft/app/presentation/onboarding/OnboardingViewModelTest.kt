package com.tracecraft.app.presentation.onboarding

import com.tracecraft.app.domain.repository.OnboardingRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class OnboardingViewModelTest {
    @Test
    fun `next advances through the onboarding pages`() {
        val repository = FakeOnboardingRepository()
        val viewModel = OnboardingViewModel(repository)

        viewModel.next(pageCount = 3)
        assertEquals(1, viewModel.uiState.value.currentPage)

        viewModel.next(pageCount = 3)
        assertEquals(2, viewModel.uiState.value.currentPage)
        assertFalse(repository.completed)
    }

    private class FakeOnboardingRepository : OnboardingRepository {
        var completed = false

        override fun hasCompletedOnboarding(): Boolean = completed

        override suspend fun markOnboardingCompleted() {
            completed = true
        }
    }
}
