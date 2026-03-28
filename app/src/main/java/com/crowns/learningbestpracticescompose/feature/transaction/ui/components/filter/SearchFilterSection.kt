package com.crowns.learningbestpracticescompose.feature.transaction.ui.components.filter

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.crowns.learningbestpracticescompose.feature.transaction.domain.model.TransactionFilter

@Composable
fun SearchFilterSection(
    searchState: TextFieldState,
    selectedFilter: TransactionFilter,
    onFilterSelected: (TransactionFilter) -> Unit,
    modifier: Modifier = Modifier
) {
    Column() {
        SearchBar(
            state = searchState
        )
        Spacer(Modifier.height(24.dp))
        CategoryFilterChips(
            selected = selectedFilter,
            onSelected = onFilterSelected
        )
    }
}