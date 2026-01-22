package com.ray.veader.data.repository

import com.ray.veader.domain.models.Book
import com.ray.veader.domain.models.Bookmark
import com.ray.veader.domain.models.Catalog
import com.ray.veader.domain.models.FileType
import com.ray.veader.domain.repositories.BookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Placeholder implementation of BookRepository.
 * To be implemented with actual Room database operations in Sprint 2.
 */
@Singleton
class BookRepositoryImpl @Inject constructor() : BookRepository {

    override fun getAllBooks(): Flow<List<Book>> = flowOf(emptyList())

    override fun getBooksByCatalog(catalogId: String): Flow<List<Book>> = flowOf(emptyList())

    override fun getFavoriteBooks(): Flow<List<Book>> = flowOf(emptyList())

    override fun searchBooks(query: String): Flow<List<Book>> = flowOf(emptyList())

    override suspend fun getBookById(bookId: String): Book? = null

    override suspend fun insertBook(book: Book) { /* TODO: Implement */ }

    override suspend fun insertBooks(books: List<Book>) { /* TODO: Implement */ }

    override suspend fun updateBook(book: Book) { /* TODO: Implement */ }

    override suspend fun deleteBook(bookId: String) { /* TODO: Implement */ }

    override suspend fun updateLastReadDate(bookId: String, timestamp: Long) { /* TODO: Implement */ }

    override suspend fun updateFavoriteStatus(bookId: String, isFavorite: Boolean) { /* TODO: Implement */ }

    override suspend fun getBookCount(): Int = 0
}

/**
 * Extension function to convert FileType string to enum
 */
fun String.toFileType(): FileType = when (this.uppercase()) {
    "EPUB" -> FileType.EPUB
    "PDF" -> FileType.PDF
    "TXT" -> FileType.TXT
    "PALMDOG" -> FileType.PALMDOG
    else -> FileType.TXT
}

/**
 * Extension function to convert FileType enum to string
 */
fun FileType.toFileTypeString(): String = when (this) {
    FileType.EPUB -> "EPUB"
    FileType.PDF -> "PDF"
    FileType.TXT -> "TXT"
    FileType.PALMDOG -> "PALMDOG"
}
