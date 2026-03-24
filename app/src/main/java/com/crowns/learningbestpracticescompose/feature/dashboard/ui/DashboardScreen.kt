package com.crowns.learningbestpracticescompose.feature.dashboard.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
//    AppScaffold()
    when (val state = uiState) {
        is DashboardUiState.Loading -> {
            Text("Cargando...")
        }

        is DashboardUiState.Success -> {
            Column(modifier = Modifier.fillMaxSize()) {
                Text(text = state.greeting)
                Text(text = "Harurin")
//                Spacer(modifier = Modifier.height())
            }
        }

        is DashboardUiState.Error -> {
            Text("Error: ${state.message}")
        }

        is DashboardUiState.Empty -> {
            Text("No hay datos para mostrar")
        }
    }
}