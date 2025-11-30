package com.example.holdingsapp.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class PortfolioSummaryTest {

    @Test
    fun `test portfolio summary calculation`() {
        val holdings = listOf(
            Holding(
                symbol = "ASHOKLEY",
                quantity = 3,
                ltp = 119.10,
                avgPrice = 115.20,
                close = 120.00
            ),
            Holding(
                symbol = "HDFC",
                quantity = 7,
                ltp = 2497.20,
                avgPrice = 2300.00,
                close = 2500.00
            )
        )

        val summary = PortfolioSummary.calculate(holdings)

        // Current value = (119.10 * 3) + (2497.20 * 7) = 357.30 + 17480.40 = 17837.70
        assertEquals(17837.70, summary.currentValue, 0.01)

        // Total investment = (115.20 * 3) + (2300.00 * 7) = 345.60 + 16100.00 = 16445.60
        assertEquals(16445.60, summary.totalInvestment, 0.01)

        // Total PNL = 17837.70 - 16445.60 = 1392.10
        assertEquals(1392.10, summary.totalPnl, 0.01)

        // Today's PNL = ((120.00 - 119.10) * 3) + ((2500.00 - 2497.20) * 7) = 2.70 + 19.60 = 22.30
        assertEquals(22.30, summary.todayPnl, 0.01)
    }

    @Test
    fun `test portfolio summary with empty holdings`() {
        val summary = PortfolioSummary.calculate(emptyList())

        assertEquals(0.0, summary.currentValue, 0.0)
        assertEquals(0.0, summary.totalInvestment, 0.0)
        assertEquals(0.0, summary.totalPnl, 0.0)
        assertEquals(0.0, summary.todayPnl, 0.0)
        assertEquals(0.0, summary.totalPnlPercentage, 0.0)
    }

    @Test
    fun `test holding calculations`() {
        val holding = Holding(
            symbol = "ICICIBANK",
            quantity = 1,
            ltp = 624.70,
            avgPrice = 489.10,
            close = 625.00
        )

        // Current value = 624.70 * 1 = 624.70
        assertEquals(624.70, holding.currentValue, 0.01)

        // Total investment = 489.10 * 1 = 489.10
        assertEquals(489.10, holding.totalInvestment, 0.01)

        // Total PNL = 624.70 - 489.10 = 135.60
        assertEquals(135.60, holding.totalPnl, 0.01)

        // Today's PNL = (625.00 - 624.70) * 1 = 0.30
        assertEquals(0.30, holding.todayPnl, 0.01)
    }
}

