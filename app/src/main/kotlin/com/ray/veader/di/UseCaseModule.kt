package com.ray.veader.di

import com.ray.veader.domain.usecases.GetBookDetailsUseCase
import com.ray.veader.domain.usecases.GetReadingPositionUseCase
import com.ray.veader.domain.usecases.ImportBooksUseCase
import com.ray.veader.domain.usecases.SaveBookmarkUseCase
import com.ray.veader.domain.usecases.SearchBooksUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideImportBooksUseCase(): ImportBooksUseCase {
        // Stub implementation
        TODO("Implement ImportBooksUseCase")
    }

    @Provides
    @Singleton
    fun provideSearchBooksUseCase(): SearchBooksUseCase {
        // Stub implementation
        TODO("Implement SearchBooksUseCase")
    }

    @Provides
    @Singleton
    fun provideGetBookDetailsUseCase(): GetBookDetailsUseCase {
        // Stub implementation
        TODO("Implement GetBookDetailsUseCase")
    }

    @Provides
    @Singleton
    fun provideSaveBookmarkUseCase(): SaveBookmarkUseCase {
        // Stub implementation
        TODO("Implement SaveBookmarkUseCase")
    }

    @Provides
    @Singleton
    fun provideGetReadingPositionUseCase(): GetReadingPositionUseCase {
        // Stub implementation
        TODO("Implement GetReadingPositionUseCase")
    }
}
