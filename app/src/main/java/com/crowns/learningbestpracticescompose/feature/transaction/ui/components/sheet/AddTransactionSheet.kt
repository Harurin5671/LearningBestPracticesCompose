package com.crowns.learningbestpracticescompose.feature.transaction.ui.components.sheet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.crowns.learningbestpracticescompose.feature.transaction.domain.model.TransactionDraft

@Composable
fun AddTransactionSheet(
    modifier: Modifier = Modifier,
    onDismiss: () -> Unit,
    onSave: (TransactionDraft) -> Unit = {},
) {
    var formState by remember {
        mutableStateOf(TransactionDraft())
    }
    val scrollState      = rememberScrollState()

    Box(
        modifier = modifier
            .fillMaxWidth()
            .fillMaxHeight(0.95f)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            // ── Header ────────────────────────────────────────────────
            SheetHeader(onDismiss = onDismiss)

            // ── Form scrollable ───────────────────────────────────────
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(scrollState)
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 120.dp),
                verticalArrangement = Arrangement.spacedBy(36.dp)
            ) {
                TypeSelector(
                    selectedType = formState.type,
                    onTypeSelected = { selectedType ->
                        formState = formState.copy(type = selectedType)
                    }
                )

                AmountInput(
                    amount = formState.amount,
                    onAmountChange = { newAmount ->
                        formState = formState.copy(amount = newAmount)
                    }
                )

                CategorySection(
                    selectedCategory = formState.category,
                    onCategorySelected = { category ->
                        formState = formState.copy(category = category)
                    }
                )

                DateAndNoteSection(
                    note = formState.note,
                    onNoteChange = { newNote ->
                        formState = formState.copy(note = newNote)
                    }
                )
            }
        }

        // ── Sticky Footer ─────────────────────────────────────────────
        StickyFooter(
            modifier = Modifier.align(Alignment.BottomCenter),
            enabled = formState.amount.isNotBlank(),
            onSave = { onSave(formState) }
        )
    }
}
