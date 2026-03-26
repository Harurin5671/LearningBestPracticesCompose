package com.crowns.learningbestpracticescompose.core.ui.scaffold

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.crowns.learningbestpracticescompose.R
import com.crowns.learningbestpracticescompose.core.navigation.Destinations
import com.crowns.learningbestpracticescompose.core.ui.theme.PrimaryLight
import com.crowns.learningbestpracticescompose.core.ui.theme.SecondaryEmerald

@Composable
fun AppScaffold(
    selectedDestination: Destinations = Destinations.Dashboard,
    onTabSelected: (Destinations) -> Unit = {},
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
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            content(paddingValues)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar() {
    TopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.AccountBalanceWallet,
                    contentDescription = null,
                    tint = PrimaryLight
                )
                Text(text = stringResource(R.string.app_name), color = PrimaryLight)
            }
        },
        actions = {
            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Notificaciones",
                    tint = PrimaryLight
                )
            }
        }
    )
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
                modifier = Modifier.weight(1f),
                item = item,
                selected = selected,
                onClick = { onTabSelected(item.destination) }
            )
        }
    }
}

@Composable
fun NavItemApp(
    modifier: Modifier = Modifier,
    item: NavItem,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(
                    bounded = true,
                    color = Color.Transparent
                ),
                onClick = onClick
            )
            .padding(vertical = 4.dp), // solo vertical, el horizontal lo maneja weight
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
            else MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1 // <- evita que el texto haga wrap en pantallas pequeñas
        )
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
