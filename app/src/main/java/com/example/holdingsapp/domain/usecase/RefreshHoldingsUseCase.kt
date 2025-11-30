package com.example.holdingsapp.domain.usecase

import com.example.holdingsapp.domain.repository.HoldingsRepository
import javax.inject.Inject

class RefreshHoldingsUseCase @Inject constructor(
    private val repository: HoldingsRepository
) {
    suspend operator fun invoke() {
        repository.refreshHoldings()
    }
}

