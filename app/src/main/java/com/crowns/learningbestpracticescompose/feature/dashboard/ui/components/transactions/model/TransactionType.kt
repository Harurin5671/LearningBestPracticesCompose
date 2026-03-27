package com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.transactions.model

import androidx.compose.ui.graphics.Color

enum class TransactionType {
    INCOME, EXPENSE;

    fun amountColor(): Color = when (this) {
        INCOME  -> Color(0xFF4EDEA3)
        EXPENSE -> Color(0xFFFFB3AD)
    }
}