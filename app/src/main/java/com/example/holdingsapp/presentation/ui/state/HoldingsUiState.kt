package com.example.holdingsapp.presentation.ui.state

import com.example.holdingsapp.domain.model.Holding
import com.example.holdingsapp.domain.model.PortfolioSummary

data class HoldingsUiState(
    val holdings: List<Holding> = emptyList(),
    val portfolioSummary: PortfolioSummary? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSummaryExpanded: Boolean = false
)

