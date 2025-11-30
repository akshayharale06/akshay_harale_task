package com.example.holdingsapp.domain.model

data class PortfolioSummary(
    val currentValue: Double,
    val totalInvestment: Double,
    val todayPnl: Double,
    val totalPnl: Double,
    val totalPnlPercentage: Double
) {
    companion object {
        fun calculate(holdings: List<Holding>): PortfolioSummary {
            val currentValue = holdings.sumOf { it.currentValue }
            val totalInvestment = holdings.sumOf { it.totalInvestment }
            val todayPnl = holdings.sumOf { it.todayPnl }
            val totalPnl = currentValue - totalInvestment
            val totalPnlPercentage = if (totalInvestment != 0.0) {
                (totalPnl / totalInvestment) * 100
            } else 0.0

            return PortfolioSummary(
                currentValue = currentValue,
                totalInvestment = totalInvestment,
                todayPnl = todayPnl,
                totalPnl = totalPnl,
                totalPnlPercentage = totalPnlPercentage
            )
        }
    }
}

