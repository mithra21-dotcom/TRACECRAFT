package com.tracecraft.app.presentation.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.tracecraft.app.di.AppContainer
import com.tracecraft.app.presentation.home.CommunityCategory
import com.tracecraft.app.presentation.home.CommunityCategoryScreen
import com.tracecraft.app.presentation.home.HomeScreen
import com.tracecraft.app.presentation.onboarding.OnboardingScreen
import com.tracecraft.app.presentation.onboarding.OnboardingViewModel
import com.tracecraft.app.presentation.splash.SplashScreen

private object Route {
    const val SPLASH = "splash"
    const val ONBOARDING = "onboarding"
    const val HOME = "home"
}

private data class AppDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector,
)

private val destinations = listOf(
    AppDestination(Route.HOME, "Home", Icons.Outlined.Home, Icons.Filled.Home),
) + CommunityCategory.entries.map { category ->
    AppDestination(category.route, category.label, category.icon, category.icon)
}

@Composable
fun TraceCraftApp(container: AppContainer) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showNavigationBar = destinations.any { it.route == currentRoute }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (showNavigationBar) {
                NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                    destinations.forEach { destination ->
                        val selected = currentRoute == destination.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(destination.route) {
                                    popUpTo(Route.HOME) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (selected) {
                                        destination.selectedIcon
                                    } else {
                                        destination.icon
                                    },
                                    contentDescription = destination.label,
                                )
                            },
                            label = { Text(destination.label) },
                        )
                    }
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Route.SPLASH,
            modifier = Modifier.padding(innerPadding),
            enterTransition = {
                fadeIn(tween(360)) + slideInHorizontally(
                    initialOffsetX = { it / 14 },
                    animationSpec = tween(360),
                )
            },
            exitTransition = { fadeOut(tween(240)) },
        ) {
            composable(Route.SPLASH) {
                SplashScreen {
                    val nextRoute = if (container.onboardingRepository.hasCompletedOnboarding()) {
                        Route.HOME
                    } else {
                        Route.ONBOARDING
                    }
                    navController.navigate(nextRoute) {
                        popUpTo(Route.SPLASH) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }
            composable(Route.ONBOARDING) {
                val viewModel: OnboardingViewModel = viewModel(factory = container.viewModelFactory)
                OnboardingScreen(viewModel) {
                    navController.navigate(Route.HOME) {
                        popUpTo(Route.ONBOARDING) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }
            composable(Route.HOME) {
                HomeScreen { category ->
                    navController.navigate(category.route) {
                        launchSingleTop = true
                    }
                }
            }
            CommunityCategory.entries.forEach { category ->
                composable(category.route) {
                    CommunityCategoryScreen(category)
                }
            }
        }
    }
}
