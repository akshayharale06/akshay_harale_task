package com.example.holdingsapp.domain.repository

import com.example.holdingsapp.domain.model.Holding
import kotlinx.coroutines.flow.Flow

interface HoldingsRepository {
    fun getHoldings(): Flow<List<Holding>>
    suspend fun refreshHoldings()
}

