package com.ray.veader.domain.repositories

import com.ray.veader.domain.models.Bookmark
import kotlinx.coroutines.flow.Flow

interface BookmarkRepository {
    fun getBookmarksForBook(bookId: String): Flow<List<Bookmark>>
    fun getBookmarksByChapter(bookId: String, chapterId: String): Flow<List<Bookmark>>
    suspend fun getBookmarkById(bookmarkId: String): Bookmark?
    suspend fun insertBookmark(bookmark: Bookmark)
    suspend fun updateBookmark(bookmark: Bookmark)
    suspend fun deleteBookmark(bookmarkId: String)
    suspend fun deleteAllBookmarksForBook(bookId: String)
    suspend fun getBookmarkCountForBook(bookId: String): Int
}
