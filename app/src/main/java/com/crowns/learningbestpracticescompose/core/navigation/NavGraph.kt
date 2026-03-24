package com.crowns.learningbestpracticescompose.core.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.crowns.learningbestpracticescompose.core.ui.scaffold.AppScaffold
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.DashboardScreen

@Composable
fun NavGraph() {
    val backStack: NavBackStack<NavKey> = rememberNavBackStack(Destinations.Dashboard)
    val currentDestination = backStack.lastOrNull() as? Destinations ?: Destinations.Dashboard

    AppScaffold(
        selectedDestination = currentDestination,
        onTabSelected = { destination ->
            // Para navegación de tabs, solemos querer resetear el stack a esa tab
            backStack.clear()
            backStack.add(destination)
        }
    ) { paddingValues ->
        NavDisplay(
            modifier = Modifier.padding(paddingValues),
            backStack = backStack,
            onBack = { 
                if (backStack.size > 1) {
                    backStack.removeLastOrNull() 
                }
            },
            entryProvider = entryProvider {
                entry<Destinations.Dashboard>{
                    DashboardScreen()
                }
                entry<Destinations.Ledger>{
                    Text("Ledger")
                }
                entry<Destinations.Budget>{
                    Text("Budget")
                }
                entry<Destinations.Vault>{
                    Text("Vault")
                }
                entry<Destinations.Trends>{
                    Text("Trends")
                }
            }
        )
    }
}
