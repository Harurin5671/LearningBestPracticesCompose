package com.crowns.learningbestpracticescompose.feature.dashboard.ui.states

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.crowns.learningbestpracticescompose.R

@Composable
fun DashboardLoadingState() {
    Text(text = stringResource(id = R.string.dashboard_loading_data))
}