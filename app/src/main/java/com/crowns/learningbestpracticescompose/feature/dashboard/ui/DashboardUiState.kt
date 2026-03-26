package com.crowns.learningbestpracticescompose.feature.dashboard.ui

enum class GreetingType {
    MORNING,
    AFTERNOON,
    NIGHT
}

sealed interface DashboardUiState {
    data object Loading: DashboardUiState
    data object Empty: DashboardUiState
    data class Success(
        val greetingType: GreetingType,
        val balance: String,
        val transactions: List<String> = emptyList()
    ): DashboardUiState
    data class Error(val message: String): DashboardUiState
}