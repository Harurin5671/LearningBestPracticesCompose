package com.crowns.learningbestpracticescompose.feature.transaction.ui

import com.crowns.learningbestpracticescompose.feature.transaction.domain.model.TransactionDraft

sealed interface TransactionUiState {
    data object Loading: TransactionUiState
    data object Empty: TransactionUiState
    data object Success: TransactionUiState
    data class Error(val message: String): TransactionUiState
}

data class TransactionFormState(
    val draft: TransactionDraft = TransactionDraft(),
    val isSaving: Boolean = false,
    val saveError: String? = null
)