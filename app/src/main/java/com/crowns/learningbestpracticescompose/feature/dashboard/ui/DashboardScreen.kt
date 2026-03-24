package com.crowns.learningbestpracticescompose.feature.dashboard.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.states.DashboardErrorState
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.states.DashboardLoadingState
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.states.DashboardSuccessState

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        is DashboardUiState.Loading -> DashboardLoadingState()

        is DashboardUiState.Success -> DashboardSuccessState(state)

        is DashboardUiState.Error -> DashboardErrorState(message = state.message)

        is DashboardUiState.Empty -> {
            Text("No hay datos para mostrar")
        }
    }
}