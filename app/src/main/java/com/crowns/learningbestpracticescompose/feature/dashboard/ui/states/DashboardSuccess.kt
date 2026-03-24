package com.crowns.learningbestpracticescompose.feature.dashboard.ui.states

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.DashboardUiState

@Composable
fun DashboardSuccessState(
    state: DashboardUiState.Success
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Text(text = state.greeting)
        Text(text = "Harurin")
    }
}