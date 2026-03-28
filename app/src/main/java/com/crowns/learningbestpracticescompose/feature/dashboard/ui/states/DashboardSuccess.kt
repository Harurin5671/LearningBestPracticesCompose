package com.crowns.learningbestpracticescompose.feature.dashboard.ui.states

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.RemoveCircleOutline
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.crowns.learningbestpracticescompose.R
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.DashboardUiState
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.greeting.GreetingHeader
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.health.HealthScoreCard
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.ledger.MonthlyLedgerSection
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.actions.QuickAction
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.actions.QuickActions
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.transactions.RecentTransactionsSection

@Composable
fun DashboardSuccessState(
    state: DashboardUiState.Success
) {
    val actions = remember {
        listOf(
            QuickAction(
                titleRes = R.string.dashboard_action_add_income,
                icon = Icons.Default.AddCircleOutline,
                iconTint = Color(0xFF4EDEA3),
                onClick = { /* Lógica */ }
            ),
            QuickAction(
                titleRes = R.string.dashboard_action_add_expense,
                icon = Icons.Default.RemoveCircleOutline,
                iconTint = Color(0xFFFFB3AD),
                onClick = { /* Lógica */ }
            ),
            QuickAction(
                titleRes = R.string.dashboard_action_view_budget,
                icon = Icons.Default.AccountBalance,
                iconTint = Color(0xFFD2BBFF),
                onClick = { /* Lógica */ }
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        GreetingHeader(state.greetingType, userName = "Haru")
        HealthScoreCard()
        Spacer(Modifier.height(56.dp))
        QuickActions(actions = actions)
        Spacer(Modifier.height(32.dp))
        MonthlyLedgerSection()
        Spacer(Modifier.height(32.dp))
        RecentTransactionsSection()
    }
}