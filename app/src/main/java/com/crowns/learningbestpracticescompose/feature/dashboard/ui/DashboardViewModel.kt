package com.crowns.learningbestpracticescompose.feature.dashboard.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.crowns.learningbestpracticescompose.core.common.AppLogger
import com.crowns.learningbestpracticescompose.feature.dashboard.domain.usecase.GetGreetingUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val getGreetingUseCase: GetGreetingUseCase,
    private val logger: AppLogger
) : ViewModel() {

    private val _uiState = MutableStateFlow<DashboardUiState>(DashboardUiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        loadDashboardData()
    }

    private fun loadDashboardData() {
        viewModelScope.launch {
            try {
                logger.d("Cargando datos del Dashboard...")
                val greetingType = getGreetingUseCase()
                _uiState.value = DashboardUiState.Success(
                    greetingType = greetingType,
                    balance = "$12,450.00"
                )
            } catch (e: Exception) {
                logger.e(e, "Error al cargar el Dashboard")
                _uiState.value = DashboardUiState.Error("No pudimos actualizar tus finanzas")
            }
        }
    }
}