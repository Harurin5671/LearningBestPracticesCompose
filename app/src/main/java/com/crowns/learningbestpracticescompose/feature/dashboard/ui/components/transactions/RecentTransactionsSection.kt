package com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.transactions

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crowns.learningbestpracticescompose.R
import com.crowns.learningbestpracticescompose.core.ui.components.AppText
import com.crowns.learningbestpracticescompose.core.ui.theme.PrimaryLight
import com.crowns.learningbestpracticescompose.feature.transaction.domain.model.TransactionCategory
import com.crowns.learningbestpracticescompose.feature.transaction.domain.model.TransactionItem
import com.crowns.learningbestpracticescompose.feature.transaction.domain.model.TransactionType

@Composable
fun RecentTransactionsSection() {
    val transactions = listOf(
        TransactionItem(
            title = "Apple Store",
            subtitle = "Nov 24 • Electronics",
            amount = "-\$1,299.00",
            amountLabel = "Debit Card • 4421",
            category = TransactionCategory.SHOPPING,
            type = TransactionType.EXPENSE
        ),
        TransactionItem(
            title = "Tech Corp Salary",
            subtitle = "Nov 23 • Income",
            amount = "+\$4,200.00",
            amountLabel = "Direct Deposit",
            category = TransactionCategory.INCOME,
            type = TransactionType.INCOME
        ),
        TransactionItem(
            title = "The Oak Bistro",
            subtitle = "Nov 22 • Dining",
            amount = "-\$84.50",
            amountLabel = "Debit Card • 0092",
            category = TransactionCategory.DINING,
            type = TransactionType.EXPENSE
        ),
        TransactionItem(
            title = "Shell Oil",
            subtitle = "Nov 21 • Transport",
            amount = "-\$62.00",
            amountLabel = "Debit Card • 4421",
            category = TransactionCategory.TRANSPORT,
            type = TransactionType.EXPENSE
        ),
        TransactionItem(
            title = "Netflix",
            subtitle = "Nov 20 • Entertainment",
            amount = "-\$19.99",
            amountLabel = "Recurring",
            category = TransactionCategory.ENTERTAINMENT,
            type = TransactionType.EXPENSE
        )
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        AppText(
            text = stringResource(R.string.dashboard_transactions_title),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        AppText(
            text = stringResource(R.string.dashboard_transactions_view_all),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryLight
        )
    }
    Spacer(Modifier.height(24.dp))
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        transactions.forEach { item ->
            TransactionCard(item = item)
        }
    }
}