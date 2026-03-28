package com.crowns.learningbestpracticescompose.feature.transaction.domain.model

import androidx.annotation.StringRes
import com.crowns.learningbestpracticescompose.R

enum class TransactionFilter(
    @param:StringRes val labelRes: Int,
    val category: TransactionCategory? = null
) {
    ALL(
        labelRes = R.string.transaction_filter_all,
        category = null
    ),
    SHOPPING(
        labelRes = R.string.transaction_category_shopping,
        category = TransactionCategory.SHOPPING
    ),
    INCOME(
        labelRes = R.string.transaction_category_income,
        category = TransactionCategory.INCOME
    ),
    DINING(
        labelRes = R.string.transaction_category_dining,
        category = TransactionCategory.DINING
    ),
    TRANSPORT(
        labelRes = R.string.transaction_category_transport,
        category = TransactionCategory.TRANSPORT
    ),
    ENTERTAINMENT(
        labelRes = R.string.transaction_category_entertainment,
        category = TransactionCategory.ENTERTAINMENT
    ),
    HOME(
        labelRes = R.string.transaction_category_home,
        category = TransactionCategory.HOME
    ),
    HEALTH(
        labelRes = R.string.transaction_category_health,
        category = TransactionCategory.HEALTH
    ),
    EDUCATION(
        labelRes = R.string.transaction_category_education,
        category = TransactionCategory.EDUCATION
    ),
    TRAVEL(
        labelRes = R.string.transaction_category_travel,
        category = TransactionCategory.TRAVEL
    ),
    UTILITIES(
        labelRes = R.string.transaction_category_utilities,
        category = TransactionCategory.UTILITIES
    ),
    OTHER(
        labelRes = R.string.transaction_category_other,
        category = TransactionCategory.OTHER
    )
}