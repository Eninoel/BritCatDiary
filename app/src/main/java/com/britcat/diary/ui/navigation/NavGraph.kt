package com.britcat.diary.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.britcat.diary.R
import com.britcat.diary.ui.diary.DiaryScreen
import com.britcat.diary.ui.health.HealthScreen
import com.britcat.diary.ui.home.HomeScreen
import com.britcat.diary.ui.profile.ProfileScreen
import com.britcat.diary.ui.statistics.StatisticsScreen

/**
 * Main navigation host for the app.
 * Contains the NavHost with all destinations and the bottom navigation bar.
 */
@Composable
fun BritCatNavHost() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Determine if we should show bottom bar and FAB
    val showBottomBar = currentRoute in Screen.bottomNavItems.map { it.route }
    val showFab = currentRoute in listOf(
        Screen.Home.route,
        Screen.Diary.route
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BritCatBottomBar(navController = navController)
            }
        },
        floatingActionButton = {
            if (showFab) {
                BritCatFab()
            }
        },
        floatingActionButtonPosition = FabPosition.End
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            // Bottom navigation destinations
            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToFeeding = { catId ->
                        navController.navigate(Screen.AddFeeding.createRoute(catId))
                    },
                    onNavigateToLitter = { catId ->
                        navController.navigate(Screen.AddLitter.createRoute(catId))
                    }
                )
            }

            composable(Screen.Diary.route) {
                DiaryScreen(
                    onEventClick = { eventId ->
                        navController.navigate(Screen.EditEvent.createRoute(eventId))
                    }
                )
            }

            composable(Screen.Statistics.route) {
                StatisticsScreen()
            }

            composable(Screen.Health.route) {
                HealthScreen()
            }

            composable(Screen.Profile.route) {
                ProfileScreen()
            }

            // Detail screens — placeholders for Stage A
            // (Full implementations come in subsequent stages)
            composable(Screen.AddFeeding.route) {
                PlaceholderScreen(title = stringResource(R.string.feeding_title))
            }

            composable(Screen.AddLitter.route) {
                PlaceholderScreen(title = stringResource(R.string.litter_title))
            }

            composable(Screen.EditEvent.route) {
                PlaceholderScreen(title = stringResource(R.string.edit))
            }

            composable(Screen.Login.route) {
                PlaceholderScreen(title = stringResource(R.string.auth_welcome))
            }
        }
    }
}

/**
 * Floating Action Button — large "+" for quick event adding.
 */
@Composable
private fun BritCatFab() {
    FloatingActionButton(
        onClick = {
            // TODO: Show bottom sheet with quick action options (Stage Б)
        },
        containerColor = MaterialTheme.colorScheme.tertiary,
        contentColor = MaterialTheme.colorScheme.onTertiary,
        shape = MaterialTheme.shapes.extraLarge
    ) {
        Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = "Add event"
        )
    }
}

/**
 * Temporary placeholder screen for routes not yet implemented.
 */
@Composable
private fun PlaceholderScreen(title: String) {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
