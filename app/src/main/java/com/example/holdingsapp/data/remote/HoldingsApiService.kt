package com.example.holdingsapp.data.remote

import com.example.holdingsapp.data.model.HoldingsResponse
import retrofit2.http.GET

interface HoldingsApiService {
    @GET("/")
    suspend fun getHoldings(): HoldingsResponse
}

