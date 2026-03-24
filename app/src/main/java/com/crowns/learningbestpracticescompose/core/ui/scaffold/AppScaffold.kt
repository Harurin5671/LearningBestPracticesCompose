package com.crowns.learningbestpracticescompose.core.ui.scaffold

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.crowns.learningbestpracticescompose.core.navigation.Destinations
import com.crowns.learningbestpracticescompose.core.ui.theme.SecondaryEmerald

@Composable
fun AppScaffold(
    selectedDestination: Destinations = Destinations.Dashboard,
    onTabSelected: (Destinations) -> Unit = {}
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { },
        bottomBar = {
            BottomNavBar(
                selectedDestinations = selectedDestination,
                onTabSelected = onTabSelected
            )
        }
    ) { paddingValues ->
        Text("Hola", modifier = Modifier.padding(paddingValues))
    }
}

@Composable
fun BottomNavBar(
    selectedDestinations: Destinations,
    onTabSelected: (Destinations) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        navItems.forEach { item ->
            val selected = selectedDestinations == item.destination
            NavItemApp(
                item = item,
                selected = selected,
                onClick = { onTabSelected(item.destination) }
            )
        }
    }
}

@Composable
fun NavItemApp(
    item: NavItem,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = item.label,
            tint = if (selected) SecondaryEmerald
            else MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = item.label,
            style = MaterialTheme.typography.labelSmall,
            color = if (selected) SecondaryEmerald
            else MaterialTheme.colorScheme.onSurfaceVariant
        )
        // Punto solo cuando está seleccionado
        Box(
            modifier = Modifier
                .size(4.dp)
                .clip(CircleShape)
                .background(
                    if (selected) SecondaryEmerald
                    else Color.Transparent
                )
        )
    }
}

data class NavItem(
    val destination: Destinations,
    val icon: ImageVector,
    val label: String
)

val navItems = listOf(
    NavItem(Destinations.Dashboard, Icons.Default.Dashboard, "Dashboard"),
    NavItem(Destinations.Ledger, Icons.Default.Receipt, "Ledger"),
    NavItem(Destinations.Budget, Icons.Default.PieChart, "Budget"),
    NavItem(Destinations.Vault, Icons.Default.Savings, "Vault"),
    NavItem(Destinations.Trends, Icons.Default.BarChart, "Trends")
)