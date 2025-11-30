package com.example.holdingsapp.data.repository

import android.util.Log
import com.example.holdingsapp.data.local.HoldingDao
import com.example.holdingsapp.data.local.HoldingEntity
import com.example.holdingsapp.data.mapper.toDomainModel
import com.example.holdingsapp.data.mapper.toEntity
import com.example.holdingsapp.data.remote.HoldingsApiService
import com.example.holdingsapp.domain.model.Holding
import com.example.holdingsapp.domain.repository.HoldingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class HoldingsRepositoryImpl @Inject constructor(
    private val apiService: HoldingsApiService,
    private val holdingDao: HoldingDao
) : HoldingsRepository {

    companion object {
        private const val TAG = "HoldingsRepository"
    }

    override fun getHoldings(): Flow<List<Holding>> {
        return holdingDao.getAllHoldings().map { entities ->
            Log.d(TAG, "Getting holdings from DB: ${entities.size} entities")
            entities.map { it.toDomainModel() }
        }
    }

    override suspend fun refreshHoldings() {
        try {
            Log.d(TAG, "Fetching holdings from API...")
            val response = apiService.getHoldings()
            val holdingsList = response.getHoldingsList()
            Log.d(TAG, "API Response received: data=${response.data}, holdingsList size=${holdingsList?.size}")
            
            val holdings = holdingsList?.mapNotNull { 
                val entity = it.toEntity()
                if (entity == null) {
                    Log.w(TAG, "Failed to map holding: $it")
                }
                entity
            } ?: emptyList()
            
            Log.d(TAG, "Mapped ${holdings.size} holdings to entities")
            
            holdingDao.deleteAllHoldings()
            if (holdings.isNotEmpty()) {
                holdingDao.insertHoldings(holdings)
                Log.d(TAG, "Inserted ${holdings.size} holdings into database")
            } else {
                Log.w(TAG, "No holdings to insert")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error refreshing holdings", e)
            throw e
        }
    }
}

