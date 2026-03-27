package com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.transactions.model

data class TransactionItem(
    val title: String,
    val subtitle: String,          // "Nov 24 • Electronics"
    val amount: String,            // "-\$1,299.00"
    val amountLabel: String,       // "Debit Card • 4421"
    val category: TransactionCategory,
    val type: TransactionType
)