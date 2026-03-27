package com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.ledger

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crowns.learningbestpracticescompose.core.ui.components.AppText
import com.crowns.learningbestpracticescompose.core.ui.theme.TextMetadata
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.base.DashboardCard
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.ledger.model.LedgerCardData

@Composable
fun LedgerMetricCard(
    data: LedgerCardData,
    modifier: Modifier = Modifier,
    color: Color = TextMetadata
) {
    DashboardCard(
        modifier = modifier,
        color = data.cardColor,
        leftBorder = data.leftBorder
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.Start
        ) {
            AppText(
                color = color,
                textResId = data.labelRes,
                allCaps = true,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp,
                fontSize = 12.sp
            )
            AppText(
                text = data.amount,
                color = data.amountColor,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
            AppText(
                text = data.subtitle,
                fontSize = 12.sp
            )
        }
    }
}