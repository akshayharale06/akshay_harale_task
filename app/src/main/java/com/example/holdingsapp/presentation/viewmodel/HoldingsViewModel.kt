package com.example.holdingsapp.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.holdingsapp.domain.model.PortfolioSummary
import com.example.holdingsapp.domain.model.Holding
import com.example.holdingsapp.domain.usecase.GetHoldingsUseCase
import com.example.holdingsapp.domain.usecase.RefreshHoldingsUseCase
import com.example.holdingsapp.presentation.ui.state.HoldingsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HoldingsViewModel @Inject constructor(
    private val getHoldingsUseCase: GetHoldingsUseCase,
    private val refreshHoldingsUseCase: RefreshHoldingsUseCase
) : ViewModel() {

    companion object {
        private const val TAG = "HoldingsViewModel"
    }

    private val _uiState = MutableStateFlow(HoldingsUiState())
    val uiState: StateFlow<HoldingsUiState> = _uiState.asStateFlow()
    
    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    init {
        loadHoldings()
        viewModelScope.launch {
            try {
                refreshHoldings()
            } catch (e: Exception) {
                Log.e(TAG, "Error in init refresh", e)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load holdings"
                )
            }
        }
    }

    private fun loadHoldings() {
        viewModelScope.launch {
            getHoldingsUseCase()
                .catch { e ->
                    Log.e(TAG, "Error loading holdings from DB", e)
                    _uiState.value = _uiState.value.copy(
                        error = e.message ?: "Unknown error occurred",
                        isLoading = false
                    )
                }
                .collect { holdings ->
                    Log.d(TAG, "Holdings collected: ${holdings.size}")
                    val summary = if (holdings.isNotEmpty()) {
                        PortfolioSummary.calculate(holdings)
                    } else {
                        null
                    }
                    _uiState.value = _uiState.value.copy(
                        holdings = holdings,
                        portfolioSummary = summary,
                        isLoading = false,
                        error = null
                    )
                }
        }
    }

    fun refreshHoldings() {
        _uiState.value = _uiState.value.copy(isLoading = true, error = null)
        viewModelScope.launch {
            try {
                refreshHoldingsUseCase()
            } catch (e: Exception) {
                Log.e(TAG, "Error refreshing holdings", e)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to refresh holdings"
                )
            }
        }
    }

    fun toggleSummaryExpanded() {
        _uiState.value = _uiState.value.copy(
            isSummaryExpanded = !_uiState.value.isSummaryExpanded
        )
    }
    
    fun showFeatureUnderDevelopment() {
        _toastMessage.value = "Feature under development, coming soon"
        viewModelScope.launch {
            kotlinx.coroutines.delay(100)
            _toastMessage.value = null
        }
    }
    
    fun clearToastMessage() {
        _toastMessage.value = null
    }
}

