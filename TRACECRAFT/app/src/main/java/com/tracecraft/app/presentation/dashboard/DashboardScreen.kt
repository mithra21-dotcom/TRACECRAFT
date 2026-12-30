package com.tracecraft.app.presentation.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tracecraft.app.presentation.components.CalculationCard
import com.tracecraft.app.presentation.components.EmptyStateCard
import com.tracecraft.app.presentation.components.MetricCard
import com.tracecraft.app.presentation.components.PageIntro
import com.tracecraft.app.presentation.components.PlannerHero
import com.tracecraft.app.presentation.components.ResponsivePage
import com.tracecraft.app.presentation.components.SectionHeading
import com.tracecraft.app.presentation.components.formatNumber

@Composable
fun DashboardScreen(
    state: DashboardUiState,
    onStartPlanning: () -> Unit,
) {
    ResponsivePage {
        item {
            PageIntro(
                eyebrow = "TRACECRAFT · RAINWATER PLANNER",
                title = "A smarter way to save every drop.",
                description = "Plan your harvest, understand your potential, and make water go further.",
            )
        }
        item { PlannerHero(onStartPlanning) }
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                MetricCard(
                    modifier = Modifier.weight(1f),
                    label = "Saved estimates",
                    value = state.calculationCount.toString(),
                    icon = Icons.Outlined.Calculate,
                )
                MetricCard(
                    modifier = Modifier.weight(1f),
                    label = "Potential water",
                    value = "${formatNumber(state.totalHarvestableLiters)} L",
                    icon = Icons.Outlined.WaterDrop,
                )
            }
        }
        item { SectionHeading("Recent estimates") }
        if (state.recentCalculations.isEmpty()) {
            item {
                EmptyStateCard(
                    title = "Your plans start here",
                    description = "Run your first estimate to see it in your recent activity.",
                )
            }
        } else {
            items(state.recentCalculations, key = { it.id }) { calculation ->
                CalculationCard(calculation)
            }
        }
    }
}
