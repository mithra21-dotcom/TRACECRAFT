package com.tracecraft.app.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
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
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.tracecraft.app.di.AppContainer
import com.tracecraft.app.presentation.calculator.CalculatorScreen
import com.tracecraft.app.presentation.calculator.CalculatorViewModel
import com.tracecraft.app.presentation.dashboard.DashboardScreen
import com.tracecraft.app.presentation.dashboard.DashboardViewModel
import com.tracecraft.app.presentation.guide.GuideScreen
import com.tracecraft.app.presentation.history.HistoryScreen
import com.tracecraft.app.presentation.history.HistoryViewModel

private data class AppDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector,
)

private object Route {
    const val HOME = "home"
    const val CALCULATE = "calculate"
    const val HISTORY = "history"
    const val GUIDE = "guide"
}

private val destinations = listOf(
    AppDestination(Route.HOME, "Home", Icons.Outlined.Home, Icons.Filled.Home),
    AppDestination(Route.CALCULATE, "Calculate", Icons.Outlined.Calculate, Icons.Filled.Calculate),
    AppDestination(Route.HISTORY, "History", Icons.Outlined.History, Icons.Filled.History),
    AppDestination(Route.GUIDE, "Guide", Icons.AutoMirrored.Outlined.MenuBook, Icons.AutoMirrored.Filled.MenuBook),
)

@Composable
fun TraceCraftApp(container: AppContainer) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                destinations.forEach { destination ->
                    val selected = currentRoute == destination.route
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            androidx.compose.material3.Icon(
                                imageVector = if (selected) destination.selectedIcon else destination.icon,
                                contentDescription = destination.label,
                            )
                        },
                        label = { Text(destination.label) },
                    )
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Route.HOME,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(Route.HOME) {
                val viewModel: DashboardViewModel = viewModel(factory = container.viewModelFactory)
                val state by viewModel.uiState.collectAsStateWithLifecycle()
                DashboardScreen(
                    state = state,
                    onStartPlanning = { navController.navigate(Route.CALCULATE) },
                )
            }
            composable(Route.CALCULATE) {
                val viewModel: CalculatorViewModel = viewModel(factory = container.viewModelFactory)
                val state by viewModel.uiState.collectAsStateWithLifecycle()
                CalculatorScreen(
                    state = state,
                    onRoofAreaChanged = viewModel::onRoofAreaChanged,
                    onRainfallChanged = viewModel::onRainfallChanged,
                    onCalculate = viewModel::calculate,
                )
            }
            composable(Route.HISTORY) {
                val viewModel: HistoryViewModel = viewModel(factory = container.viewModelFactory)
                val state by viewModel.uiState.collectAsStateWithLifecycle()
                HistoryScreen(state)
            }
            composable(Route.GUIDE) {
                GuideScreen()
            }
        }
    }
}
