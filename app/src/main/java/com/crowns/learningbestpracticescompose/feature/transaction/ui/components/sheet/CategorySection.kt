package com.crowns.learningbestpracticescompose.feature.transaction.ui.components.sheet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.crowns.learningbestpracticescompose.feature.transaction.domain.model.TransactionCategory
import kotlin.collections.chunked
import kotlin.collections.forEach

@Composable
fun CategorySection(
    selectedCategory: TransactionCategory,
    onCategorySelected: (TransactionCategory) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SheetSectionLabel("CATEGORY")

        // Dividimos en filas de 4
        val rows = TransactionCategory.entries.chunked(4)

        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            rows.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    row.forEach { category ->
                        CategoryChip(
                            category = category,
                            isSelected = selectedCategory == category,
                            onClick = { onCategorySelected(category) }
                        )
                    }
                    // rellena si la fila no está completa
                    repeat(4 - row.size) {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
