package com.tracecraft.app.presentation.history

import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.History
import androidx.compose.runtime.Composable
import com.tracecraft.app.presentation.components.CalculationCard
import com.tracecraft.app.presentation.components.EmptyStateCard
import com.tracecraft.app.presentation.components.PageIntro
import com.tracecraft.app.presentation.components.ResponsivePage

@Composable
fun HistoryScreen(state: HistoryUiState) {
    ResponsivePage {
        item {
            PageIntro(
                eyebrow = "YOUR ACTIVITY",
                title = "Estimate history",
                description = "Your saved rainwater harvest plans, all in one place.",
            )
        }
        if (state.isLoading) {
            item {
                EmptyStateCard(
                    title = "Loading your estimates",
                    description = "Your saved plans will appear here.",
                    icon = Icons.Outlined.History,
                )
            }
        } else if (state.calculations.isEmpty()) {
            item {
                EmptyStateCard(
                    title = "Nothing saved yet",
                    description = "Your completed estimates will be saved here automatically.",
                    icon = Icons.Outlined.History,
                )
            }
        } else {
            items(state.calculations, key = { it.id }) { calculation ->
                CalculationCard(calculation)
            }
        }
    }
}
