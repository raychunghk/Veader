package com.ray.veader.domain.repositories

import com.ray.veader.domain.models.Book
import kotlinx.coroutines.flow.Flow

interface BookRepository {
    fun getAllBooks(): Flow<List<Book>>
    fun getBooksByCatalog(catalogId: String): Flow<List<Book>>
    fun getFavoriteBooks(): Flow<List<Book>>
    fun searchBooks(query: String): Flow<List<Book>>
    suspend fun getBookById(bookId: String): Book?
    suspend fun insertBook(book: Book)
    suspend fun insertBooks(books: List<Book>)
    suspend fun updateBook(book: Book)
    suspend fun deleteBook(bookId: String)
    suspend fun updateLastReadDate(bookId: String, timestamp: Long)
    suspend fun updateFavoriteStatus(bookId: String, isFavorite: Boolean)
    suspend fun getBookCount(): Int
}
