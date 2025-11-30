package com.example.holdingsapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [HoldingEntity::class],
    version = 1,
    exportSchema = false
)
abstract class HoldingsDatabase : RoomDatabase() {
    abstract fun holdingDao(): HoldingDao
}

