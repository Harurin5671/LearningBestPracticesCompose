package com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.transactions

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.base.CircleIconBox
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.base.DashboardCard
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.transactions.model.TransactionItem

@Composable
fun TransactionCard(
    item: TransactionItem,
    modifier: Modifier = Modifier
) {
    DashboardCard(
        modifier = modifier,
        color = Color(0xFF181C22)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            TransactionInfo(item = item)        // 👈 lado izquierdo
            TransactionAmount(item = item)      // 👈 lado derecho
        }
    }
}

@Composable
private fun TransactionInfo(item: TransactionItem) {
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        CircleIconBox(
            icon = item.category.icon,
            backgroundColor = Color(0xFF31353C),
            contentDescription = item.category.name
        )
        Column {
            AppText(text = item.title, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            AppText(text = item.subtitle, fontSize = 12.sp, color = TextMetadata)
        }
    }
}

@Composable
private fun TransactionAmount(item: TransactionItem) {
    Column(horizontalAlignment = Alignment.End) {
        AppText(
            text = item.amount,
            fontSize = 16.sp,
            color = item.type.amountColor(),
            fontWeight = FontWeight.Bold
        )
        AppText(
            text = item.amountLabel,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            allCaps = true
        )
    }
}