package com.tracecraft.app.presentation.guide

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.TipsAndUpdates
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.tracecraft.app.presentation.components.PageIntro
import com.tracecraft.app.presentation.components.ResponsivePage
import com.tracecraft.app.ui.theme.TraceBlue
import com.tracecraft.app.ui.theme.TraceBlueTint

private data class GuideTip(
    val title: String,
    val description: String,
    val icon: ImageVector,
)

private val guideTips = listOf(
    GuideTip(
        title = "Start with your catchment area",
        description = "Measure the roof’s horizontal footprint. A larger connected roof can collect more rain.",
        icon = Icons.Outlined.Home,
    ),
    GuideTip(
        title = "Use local rainfall data",
        description = "Choose rainfall for the season or period you want to plan for, in millimetres.",
        icon = Icons.Outlined.WaterDrop,
    ),
    GuideTip(
        title = "Plan for real-world losses",
        description = "The estimate applies an 80% collection factor. First-flush diversion, leaks, and evaporation can reduce actual yield.",
        icon = Icons.Outlined.TipsAndUpdates,
    ),
    GuideTip(
        title = "Keep storage and maintenance in mind",
        description = "Match tank capacity to your expected demand, keep gutters clear, and use appropriate filtration.",
        icon = Icons.Outlined.TipsAndUpdates,
    ),
)

@Composable
fun GuideScreen() {
    ResponsivePage {
        item {
            PageIntro(
                eyebrow = "RAINWATER BASICS",
                title = "A little knowledge goes a long way.",
                description = "Practical pointers for making your rainwater plan more useful.",
            )
        }
        items(guideTips) { tip ->
            GuideTipCard(tip)
        }
    }
}

@Composable
private fun GuideTipCard(tip: GuideTip) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.Top,
        ) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = TraceBlueTint,
                contentColor = TraceBlue,
            ) {
                Icon(
                    imageVector = tip.icon,
                    contentDescription = null,
                    modifier = Modifier.padding(11.dp),
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(tip.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(
                    tip.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
