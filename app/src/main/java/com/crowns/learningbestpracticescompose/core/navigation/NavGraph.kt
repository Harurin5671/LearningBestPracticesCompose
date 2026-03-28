package com.crowns.learningbestpracticescompose.core.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.crowns.learningbestpracticescompose.core.ui.components.AppFab
import com.crowns.learningbestpracticescompose.core.ui.components.AppText
import com.crowns.learningbestpracticescompose.core.ui.scaffold.AppScaffold
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.DashboardScreen
import com.crowns.learningbestpracticescompose.feature.transaction.ui.TransactionScreen
import com.crowns.learningbestpracticescompose.feature.transaction.ui.components.sheet.AddTransactionSheet

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph() {
    val backStack: NavBackStack<NavKey> = rememberNavBackStack(Destinations.Dashboard)
    val currentDestination = backStack.lastOrNull() as? Destinations ?: Destinations.Dashboard
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var activeSheet by remember { mutableStateOf<ActiveSheet>(ActiveSheet.None) }

    AppScaffold(
        selectedDestination = currentDestination,
        onTabSelected = { destination ->
            backStack.clear()
            backStack.add(destination)
        },
        floatingActionButton = {
            when (currentDestination) {
                Destinations.Ledger -> AppFab(
                    onClick = { activeSheet = ActiveSheet.AddTransaction }  // 👈
                )

                Destinations.Vault -> AppFab(
                    onClick = { activeSheet = ActiveSheet.AddVault }        // 👈
                )

                else -> {}
            }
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
                entry<Destinations.Dashboard> {
                    DashboardScreen()
                }
                entry<Destinations.Ledger> {
                    TransactionScreen()
                }
                entry<Destinations.Budget> {
                    Text("Budget")
                }
                entry<Destinations.Vault> {
                    Text("Vault")
                }
                entry<Destinations.Trends> {
                    Text("Trends")
                }
            }
        )
    }

    when (activeSheet) {
        is ActiveSheet.AddTransaction -> {
            ModalBottomSheet(
                containerColor = Color(0xFF1C2026),
                onDismissRequest = { activeSheet = ActiveSheet.None },
                sheetState = sheetState,
                shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
                dragHandle = null,
            ) {
                AddTransactionSheet(
                    onDismiss = { activeSheet = ActiveSheet.None },
                )
            }
        }

        is ActiveSheet.AddVault -> {
            ModalBottomSheet(
                containerColor = Color(0xFF1C2026),
                onDismissRequest = { activeSheet = ActiveSheet.None },
                sheetState = sheetState,
                shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
                dragHandle = null,
            ) {
                AddVaultSheet(
                    onDismiss = { activeSheet = ActiveSheet.None }
                )
            }
        }

        is ActiveSheet.None -> {}   // 👈 no muestra nada
    }
}

@Composable
fun AddVaultSheet(
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        AppText(
            text = "Add Vault",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
        // 👇 aquí irá el formulario
        Spacer(Modifier.height(200.dp))
    }
}

