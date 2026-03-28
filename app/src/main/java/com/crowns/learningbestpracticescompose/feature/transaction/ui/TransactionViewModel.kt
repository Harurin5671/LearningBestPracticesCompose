package com.crowns.learningbestpracticescompose.feature.transaction.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.crowns.learningbestpracticescompose.core.common.AppLogger
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val logger: AppLogger
) : ViewModel() {
    private val _uiState = MutableStateFlow<TransactionUiState>(TransactionUiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        loadTransactionData()
    }

    private fun loadTransactionData() {
        viewModelScope.launch {
            try {
                logger.d("Cargando datos del Ledger...")
                _uiState.value = TransactionUiState.Success
            } catch (e: Exception) {
                logger.e(e, "Error al cargar el Ledger")
                _uiState.value = TransactionUiState.Error("No pudimos actualizar tus finanzas")
            }
        }
    }
}