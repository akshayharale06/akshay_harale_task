package com.example.holdingsapp.data.mapper

import com.example.holdingsapp.data.local.HoldingEntity
import com.example.holdingsapp.data.model.HoldingDto
import com.example.holdingsapp.domain.model.Holding

fun HoldingDto.toDomainModel(): Holding? {
    return if (symbol != null && quantity != null && ltp != null && avgPrice != null && close != null) {
        Holding(
            symbol = symbol,
            quantity = quantity,
            ltp = ltp,
            avgPrice = avgPrice,
            close = close
        )
    } else {
        null
    }
}

fun HoldingDto.toEntity(): HoldingEntity? {
    return if (symbol != null && quantity != null && ltp != null && avgPrice != null && close != null) {
        HoldingEntity(
            symbol = symbol,
            quantity = quantity,
            ltp = ltp,
            avgPrice = avgPrice,
            close = close
        )
    } else {
        null
    }
}

fun HoldingEntity.toDomainModel(): Holding {
    return Holding(
        symbol = symbol,
        quantity = quantity,
        ltp = ltp,
        avgPrice = avgPrice,
        close = close
    )
}

