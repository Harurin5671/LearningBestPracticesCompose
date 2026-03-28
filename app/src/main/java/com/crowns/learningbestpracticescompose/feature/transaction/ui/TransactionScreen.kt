package com.crowns.learningbestpracticescompose.feature.transaction.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.crowns.learningbestpracticescompose.core.ui.components.AppText
import com.crowns.learningbestpracticescompose.feature.transaction.ui.states.TransactionErrorState
import com.crowns.learningbestpracticescompose.feature.transaction.ui.states.TransactionLoadingState
import com.crowns.learningbestpracticescompose.feature.transaction.ui.states.TransactionSuccessState

@Composable
fun TransactionScreen(
    viewModel: TransactionViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        is TransactionUiState.Loading -> TransactionLoadingState()
        is TransactionUiState.Success -> TransactionSuccessState()
        is TransactionUiState.Error -> TransactionErrorState()
        is TransactionUiState.Empty -> {
            AppText("No hay datos para mostrar")
        }
    }
}