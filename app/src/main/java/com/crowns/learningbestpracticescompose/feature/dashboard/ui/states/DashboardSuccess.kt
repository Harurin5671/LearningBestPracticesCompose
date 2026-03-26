package com.crowns.learningbestpracticescompose.feature.dashboard.ui.states

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.RemoveCircleOutline
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crowns.learningbestpracticescompose.R
import com.crowns.learningbestpracticescompose.core.ui.theme.TextMetadata
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.DashboardUiState
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.AppText
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.GreetingHeader
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.HealthScoreCard
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.MonthlyLedgerSection
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.QuickAction
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.QuickActions
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.base.DashboardCard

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
        GreetingHeader(state.greetingType)
        HealthScoreCard()
        Spacer(Modifier.height(56.dp))
        QuickActions(actions = actions)
        Spacer(Modifier.height(32.dp))
        MonthlyLedgerSection()
    }
}