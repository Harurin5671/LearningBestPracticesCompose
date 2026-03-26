package com.crowns.learningbestpracticescompose.feature.dashboard.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crowns.learningbestpracticescompose.R
import com.crowns.learningbestpracticescompose.core.ui.theme.TextMetadata
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.base.DashboardCard

@Composable
fun MonthlyLedgerSection(
    modifier: Modifier = Modifier,
    balance: String = "\$42,920.50",
    percentageChange: String = "2.4",
) {
    Column(modifier = modifier) {
        AppText(
            text = stringResource(R.string.dashboard_monthly_ledger_title),
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
        Spacer(Modifier.height(24.dp))
        DashboardCard(
            color = Color(0xFF262A31)
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.Start
            ) {
                AppText(
                    text = stringResource(R.string.dashboard_monthly_ledger_total_balance),
                    allCaps = true,
                    color = TextMetadata,
                    fontSize = 12.sp
                )
                AppText(text = balance, fontWeight = FontWeight.Bold, fontSize = 30.sp)
                AppText(
                    text = stringResource(
                        R.string.dashboard_monthly_ledger_vs_last_month,
                        percentageChange
                    ),
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = Color(0xFF4EDEA3)
                )
            }
        }
    }
}