package com.crowns.learningbestpracticescompose.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.DashboardScreen

@Composable
fun NavGraph() {
    val backStack: NavBackStack<NavKey> = rememberNavBackStack(Destinations.Dashboard)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Destinations.Dashboard>{
                DashboardScreen()
            }
            entry<Destinations.Ledger>{
                DashboardScreen()
            }
            entry<Destinations.Budget>{
                DashboardScreen()
            }
            entry<Destinations.Vault>{
                DashboardScreen()
            }
            entry<Destinations.Trends>{
                DashboardScreen()
            }
        }
    )
}