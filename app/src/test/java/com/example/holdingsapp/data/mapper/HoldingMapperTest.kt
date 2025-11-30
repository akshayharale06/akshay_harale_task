package com.example.holdingsapp.data.mapper

import com.example.holdingsapp.data.model.HoldingDto
import org.junit.Assert.*
import org.junit.Test

class HoldingMapperTest {

    @Test
    fun `test mapping HoldingDto to domain model with valid data`() {
        val dto = HoldingDto(
            symbol = "ASHOKLEY",
            quantity = 3,
            ltp = 119.10,
            avgPrice = 115.20,
            close = 120.00
        )

        val domainModel = dto.toDomainModel()

        assertNotNull(domainModel)
        assertEquals("ASHOKLEY", domainModel?.symbol)
        assertEquals(3, domainModel?.quantity)
        domainModel?.ltp?.let { assertEquals(119.10, it, 0.01) }
        domainModel?.avgPrice?.let { assertEquals(115.20, it, 0.01) }
        domainModel?.close?.let { assertEquals(120.00, it, 0.01) }
    }

    @Test
    fun `test mapping HoldingDto to domain model with null values returns null`() {
        val dto = HoldingDto(
            symbol = null,
            quantity = 3,
            ltp = 119.10,
            avgPrice = 115.20,
            close = 120.00
        )

        val domainModel = dto.toDomainModel()

        assertNull(domainModel)
    }

    @Test
    fun `test mapping HoldingDto to entity with valid data`() {
        val dto = HoldingDto(
            symbol = "HDFC",
            quantity = 7,
            ltp = 2497.20,
            avgPrice = 2300.00,
            close = 2500.00
        )

        val entity = dto.toEntity()

        assertNotNull(entity)
        assertEquals("HDFC", entity?.symbol)
        assertEquals(7, entity?.quantity)
        entity?.ltp?.let { assertEquals(2497.20, it, 0.01) }
        entity?.avgPrice?.let { assertEquals(2300.00, it, 0.01) }
        entity?.close?.let { assertEquals(2500.00, it, 0.01) }
    }

    @Test
    fun `test mapping HoldingEntity to domain model`() {
        val entity = com.example.holdingsapp.data.local.HoldingEntity(
            symbol = "ICICIBANK",
            quantity = 1,
            ltp = 624.70,
            avgPrice = 489.10,
            close = 625.00
        )

        val domainModel = entity.toDomainModel()

        assertEquals("ICICIBANK", domainModel.symbol)
        assertEquals(1, domainModel.quantity)
        assertEquals(624.70, domainModel.ltp, 0.01)
        assertEquals(489.10, domainModel.avgPrice, 0.01)
        assertEquals(625.00, domainModel.close, 0.01)
    }
}

