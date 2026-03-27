package com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.ledger

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crowns.learningbestpracticescompose.R
import com.crowns.learningbestpracticescompose.core.ui.components.AppText
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.base.LeftBorder
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.ledger.model.LedgerCardData

@Composable
fun MonthlyLedgerSection(
    modifier: Modifier = Modifier,
    balance: String = "\$42,920.50",
    percentageChange: String = "2.4",
) {
    val metrics = listOf(
        LedgerCardData(
            labelRes = R.string.dashboard_monthly_ledger_income,
            amount = "\$8,400.00",
            amountColor = Color(0xFF4EDEA3),
            subtitle = "12 active streams",
            cardColor = Color(0xFF1C2026),
            leftBorder = LeftBorder(color = Color(0xFF4EDEA3))
        ),
        LedgerCardData(
            labelRes = R.string.dashboard_monthly_ledger_expenses,
            amount = "\$3,240.18",
            amountColor = Color(0xFFFFB3AD),
            subtitle = "Within budget (82%)",
            cardColor = Color(0xFF1C2026),
            leftBorder = LeftBorder(color = Color(0xFFFFB3AD))
        )
    )

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(28.dp)) {
        AppText(
            text = stringResource(R.string.dashboard_monthly_ledger_title),
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
        BalanceSummaryCard(
            balance = balance,
            percentageChange = percentageChange
        )
        metrics.forEach { data ->
            LedgerMetricCard(data = data)
        }
    }
}

