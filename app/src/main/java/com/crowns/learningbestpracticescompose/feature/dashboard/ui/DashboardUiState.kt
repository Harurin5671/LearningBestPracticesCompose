package com.crowns.learningbestpracticescompose.feature.dashboard.ui

sealed interface DashboardUiState {
    data object Loading: DashboardUiState
    data object Empty: DashboardUiState
    data class Success(
        val greeting: String,
        val balance: String,
        val transactions: List<String> = emptyList()
    ): DashboardUiState
    data class Error(val message: String): DashboardUiState
}