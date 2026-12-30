package com.tracecraft.app.presentation.home

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Pets
import androidx.compose.material.icons.outlined.Search
import androidx.compose.ui.graphics.vector.ImageVector

enum class CommunityCategory(
    val route: String,
    val label: String,
    val headline: String,
    val description: String,
    val icon: ImageVector,
    val shortDescription: String,
) {
    LOST_ITEMS(
        route = "lost",
        label = "Lost items",
        headline = "Help a lost item find its way back.",
        description = "Share clear details and the last-seen area so neighbors know what to look for.",
        icon = Icons.Outlined.Search,
        shortDescription = "Find a missing belonging",
    ),
    FOUND_ITEMS(
        route = "found",
        label = "Found items",
        headline = "Found something? Help it get home.",
        description = "A thoughtful description can help a found belonging reconnect with its owner.",
        icon = Icons.Outlined.CheckCircle,
        shortDescription = "Return something you found",
    ),
    MISSING_PETS(
        route = "pets",
        label = "Missing pets",
        headline = "Bring a beloved pet home.",
        description = "Clear photos, recent sightings, and caring neighbors can make a real difference.",
        icon = Icons.Outlined.Pets,
        shortDescription = "Help find a missing pet",
    ),
}
