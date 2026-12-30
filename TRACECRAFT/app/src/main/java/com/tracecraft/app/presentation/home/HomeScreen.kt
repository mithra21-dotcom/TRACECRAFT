package com.tracecraft.app.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import com.tracecraft.app.presentation.components.ResponsivePage
import com.tracecraft.app.presentation.components.TraceCraftMark
import com.tracecraft.app.ui.theme.TraceBlue
import com.tracecraft.app.ui.theme.TraceBlueDark
import com.tracecraft.app.ui.theme.TraceBlueTint

@Composable
fun HomeScreen(
    onCategorySelected: (CommunityCategory) -> Unit,
) {
    ResponsivePage {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                TraceCraftMark(Modifier.size(38.dp))
                Column(modifier = Modifier.padding(start = 12.dp)) {
                    Text(
                        "TRACECRAFT",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.3.sp,
                    )
                    Text(
                        "Together, we find what matters.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = TraceBlueDark),
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.VolunteerActivism,
                        contentDescription = null,
                        modifier = Modifier.size(32.dp),
                        tint = TraceBlueTint,
                    )
                    Text(
                        text = "A little help can bring a lot back.",
                        color = androidx.compose.ui.graphics.Color.White,
                        style = MaterialTheme.typography.headlineSmall,
                    )
                    Text(
                        text = "Connect with your community to find lost belongings and help missing pets get home.",
                        color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.84f),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    Button(
                        onClick = { onCategorySelected(CommunityCategory.LOST_ITEMS) },
                        shape = RoundedCornerShape(14.dp),
                    ) {
                        Text("Explore lost items")
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.padding(start = 8.dp).size(18.dp),
                        )
                    }
                }
            }
        }
        item {
            Text(
                "How can we help?",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }
        items(CommunityCategory.entries) { category ->
            CommunityCategoryCard(
                category = category,
                onClick = { onCategorySelected(category) },
            )
        }
    }
}

@Composable
fun CommunityCategoryCard(
    category: CommunityCategory,
    onClick: () -> Unit,
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = category.icon,
                contentDescription = null,
                modifier = Modifier.size(28.dp),
                tint = TraceBlue,
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(category.label, style = MaterialTheme.typography.titleMedium)
                Text(
                    category.shortDescription,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                contentDescription = "Open ${category.label}",
                tint = TraceBlue,
            )
        }
    }
}
