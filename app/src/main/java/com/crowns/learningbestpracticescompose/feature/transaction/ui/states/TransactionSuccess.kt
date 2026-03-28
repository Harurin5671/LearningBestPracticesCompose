package com.crowns.learningbestpracticescompose.feature.transaction.ui.states

import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import com.crowns.learningbestpracticescompose.feature.transaction.domain.model.TransactionFilter
import com.crowns.learningbestpracticescompose.feature.transaction.ui.components.filter.SearchFilterSection

@Composable
fun TransactionSuccessState() {
    val searchState = rememberTextFieldState()
    SearchFilterSection(
        searchState = searchState,
        selectedFilter = TransactionFilter.ALL,
        onFilterSelected = {}
    )
}