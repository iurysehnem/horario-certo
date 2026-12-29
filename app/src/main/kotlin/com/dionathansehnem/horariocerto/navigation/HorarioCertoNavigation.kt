package com.dionathansehnem.horariocerto.navigation

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.dionathansehnem.horariocerto.R
import com.dionathansehnem.horariocerto.feature.clients.ClientsScreen
import com.dionathansehnem.horariocerto.feature.returns.ReturnsScreen
import com.dionathansehnem.horariocerto.feature.schedule.ScheduleScreen
import com.dionathansehnem.horariocerto.feature.today.TodayScreen

private enum class TopLevelDestination(
    val route: String,
    @StringRes val labelRes: Int,
    val icon: ImageVector,
) {
    TODAY("hoje", R.string.nav_today, Icons.Filled.Home),
    SCHEDULE("agenda", R.string.nav_schedule, Icons.Filled.DateRange),
    CLIENTS("clientes", R.string.nav_clients, Icons.Filled.Person),
    RETURNS("retornos", R.string.nav_returns, Icons.Filled.Refresh),
}

@Composable
fun HorarioCertoApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                TopLevelDestination.entries.forEach { destination ->
                    NavigationBarItem(
                        selected = currentRoute == destination.route,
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
                            Icon(imageVector = destination.icon, contentDescription = null)
                        },
                        label = {
                            Text(text = stringResource(destination.labelRes))
                        },
                    )
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = TopLevelDestination.TODAY.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(TopLevelDestination.TODAY.route) { TodayScreen() }
            composable(TopLevelDestination.SCHEDULE.route) { ScheduleScreen() }
            composable(TopLevelDestination.CLIENTS.route) { ClientsScreen() }
            composable(TopLevelDestination.RETURNS.route) { ReturnsScreen() }
        }
    }
}
