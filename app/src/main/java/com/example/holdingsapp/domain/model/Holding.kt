package com.example.holdingsapp.domain.model

data class Holding(
    val symbol: String,
    val quantity: Int,
    val ltp: Double,
    val avgPrice: Double,
    val close: Double
) {
    val currentValue: Double
        get() = ltp * quantity

    val totalInvestment: Double
        get() = avgPrice * quantity

    val totalPnl: Double
        get() = currentValue - totalInvestment

    val totalPnlPercentage: Double
        get() = if (totalInvestment != 0.0) (totalPnl / totalInvestment) * 100 else 0.0

    val todayPnl: Double
        get() = (close - ltp) * quantity
}

