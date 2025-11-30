package com.example.holdingsapp.di

import android.content.Context
import androidx.room.Room
import com.example.holdingsapp.data.local.HoldingsDatabase
import com.example.holdingsapp.data.local.HoldingDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): HoldingsDatabase {
        return Room.databaseBuilder(
            context,
            HoldingsDatabase::class.java,
            "holdings_database"
        ).build()
    }

    @Provides
    fun provideHoldingDao(database: HoldingsDatabase): HoldingDao {
        return database.holdingDao()
    }
}

