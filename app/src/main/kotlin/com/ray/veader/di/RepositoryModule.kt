package com.ray.veader.di

import com.ray.veader.domain.repositories.BookRepository
import com.ray.veader.domain.repositories.BookmarkRepository
import com.ray.veader.domain.repositories.SettingsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideBookRepository(): BookRepository {
        // Stub implementation - to be replaced with actual repository
        TODO("Implement BookRepository with actual data source")
    }

    @Provides
    @Singleton
    fun provideBookmarkRepository(): BookmarkRepository {
        // Stub implementation - to be replaced with actual repository
        TODO("Implement BookmarkRepository with actual data source")
    }

    @Provides
    @Singleton
    fun provideSettingsRepository(): SettingsRepository {
        // Stub implementation - to be replaced with actual repository
        TODO("Implement SettingsRepository with actual data source")
    }
}
