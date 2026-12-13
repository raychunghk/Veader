package com.ray.veader.di

import androidx.room.Room
import com.ray.veader.data.local.database.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(): AppDatabase {
        return Room.databaseBuilder(
            null, // Application context will be injected by Room
            AppDatabase::class.java,
            "veader_database"
        )
            .fallbackToDestructiveMigration()
            .build()
    }
}
