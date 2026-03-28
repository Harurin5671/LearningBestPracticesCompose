package com.crowns.learningbestpracticescompose.feature.transaction.domain.model

data class TransactionDraft(
    val amount: String = "",
    val type: TransactionType = TransactionType.EXPENSE,
    val category: TransactionCategory = TransactionCategory.SHOPPING,
    val note: String = ""
)