package com.example.holdingsapp.domain.usecase

import com.example.holdingsapp.domain.model.Holding
import com.example.holdingsapp.domain.repository.HoldingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetHoldingsUseCase @Inject constructor(
    private val repository: HoldingsRepository
) {
    operator fun invoke(): Flow<List<Holding>> {
        return repository.getHoldings()
    }
}

