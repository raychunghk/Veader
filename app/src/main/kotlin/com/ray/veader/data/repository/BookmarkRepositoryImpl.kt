package com.ray.veader.data.repository

import com.ray.veader.domain.models.Bookmark
import com.ray.veader.domain.repositories.BookmarkRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Placeholder implementation of BookmarkRepository.
 * To be implemented with actual Room database operations in Sprint 2.
 */
@Singleton
class BookmarkRepositoryImpl @Inject constructor() : BookmarkRepository {

    override fun getBookmarksForBook(bookId: String): Flow<List<Bookmark>> = flowOf(emptyList())

    override fun getBookmarksByChapter(bookId: String, chapterId: String): Flow<List<Bookmark>> = flowOf(emptyList())

    override suspend fun getBookmarkById(bookmarkId: String): Bookmark? = null

    override suspend fun insertBookmark(bookmark: Bookmark) { /* TODO: Implement */ }

    override suspend fun updateBookmark(bookmark: Bookmark) { /* TODO: Implement */ }

    override suspend fun deleteBookmark(bookmarkId: String) { /* TODO: Implement */ }

    override suspend fun deleteAllBookmarksForBook(bookId: String) { /* TODO: Implement */ }

    override suspend fun getBookmarkCountForBook(bookId: String): Int = 0
}
