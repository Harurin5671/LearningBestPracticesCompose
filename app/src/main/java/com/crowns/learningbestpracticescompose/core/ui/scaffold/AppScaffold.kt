package com.crowns.learningbestpracticescompose.core.ui.scaffold

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.crowns.learningbestpracticescompose.R
import com.crowns.learningbestpracticescompose.core.navigation.Destinations
import com.crowns.learningbestpracticescompose.core.ui.components.AppTopBar
import com.crowns.learningbestpracticescompose.core.ui.components.BottomNavBar

@Composable
fun AppScaffold(
    selectedDestination: Destinations = Destinations.Dashboard,
    onTabSelected: (Destinations) -> Unit = {},
    floatingActionButton: @Composable () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { AppTopBar() },
        bottomBar = {
            BottomNavBar(
                selectedDestinations = selectedDestination,
                onTabSelected = onTabSelected
            )
        },
        floatingActionButton = floatingActionButton
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            content(paddingValues)
        }
    }
}

data class NavItem(
    val destination: Destinations,
    val icon: ImageVector,
    val labelRes: Int
)

val navItems = listOf(
    NavItem(Destinations.Dashboard, Icons.Default.Dashboard, R.string.nav_dashboard),
    NavItem(Destinations.Ledger, Icons.Default.Receipt, R.string.nav_ledger),
    NavItem(Destinations.Budget, Icons.Default.PieChart, R.string.nav_budget),
    NavItem(Destinations.Vault, Icons.Default.Savings, R.string.nav_vault),
    NavItem(Destinations.Trends, Icons.Default.BarChart, R.string.nav_trends)
)
