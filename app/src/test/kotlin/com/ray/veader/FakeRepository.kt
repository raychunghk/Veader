package com.ray.veader

import com.ray.veader.domain.models.Book
import com.ray.veader.domain.models.Bookmark
import com.ray.veader.domain.models.Catalog
import com.ray.veader.domain.models.FileType
import com.ray.veader.domain.models.ReaderSettings
import com.ray.veader.domain.repositories.BookRepository
import com.ray.veader.domain.repositories.BookmarkRepository
import com.ray.veader.domain.repositories.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map

/**
 * Fake repository implementations for testing use cases.
 */
class FakeBookRepository : BookRepository {

    private val books = MutableStateFlow<List<Book>>(emptyList())

    override fun getAllBooks(): Flow<List<Book>> = books

    override fun getBooksByCatalog(catalogId: String): Flow<List<Book>> =
        books.map { list -> list.filter { it.catalogId == catalogId } }

    override fun getFavoriteBooks(): Flow<List<Book>> =
        books.map { list -> list.filter { it.isFavorite } }

    override fun searchBooks(query: String): Flow<List<Book>> =
        books.map { list -> list.filter { it.title.contains(query, ignoreCase = true) ||
                it.author?.contains(query, ignoreCase = true) == true } }

    override suspend fun getBookById(bookId: String): Book? =
        books.value.find { it.id == bookId }

    override suspend fun insertBook(book: Book) {
        books.value = books.value + book
    }

    override suspend fun insertBooks(newBooks: List<Book>) {
        books.value = books.value + newBooks
    }

    override suspend fun updateBook(book: Book) {
        books.value = books.value.map { if (it.id == book.id) book else it }
    }

    override suspend fun deleteBook(bookId: String) {
        books.value = books.value.filter { it.id != bookId }
    }

    override suspend fun updateLastReadDate(bookId: String, timestamp: Long) {
        books.value = books.value.map {
            if (it.id == bookId) it.copy(lastReadDate = timestamp) else it
        }
    }

    override suspend fun updateFavoriteStatus(bookId: String, isFavorite: Boolean) {
        books.value = books.value.map {
            if (it.id == bookId) it.copy(isFavorite = isFavorite) else it
        }
    }

    override suspend fun getBookCount(): Int = books.value.size

    fun setBooks(bookList: List<Book>) {
        books.value = bookList
    }

    fun clearBooks() {
        books.value = emptyList()
    }
}

class FakeBookmarkRepository : BookmarkRepository {

    private val bookmarks = MutableStateFlow<List<Bookmark>>(emptyList())

    override fun getBookmarksForBook(bookId: String): Flow<List<Bookmark>> =
        bookmarks.map { list -> list.filter { it.bookId == bookId } }

    override fun getBookmarksByChapter(bookId: String, chapterId: String): Flow<List<Bookmark>> =
        bookmarks.map { list -> list.filter { it.bookId == bookId && it.chapterId == chapterId } }

    override suspend fun getBookmarkById(bookmarkId: String): Bookmark? =
        bookmarks.value.find { it.id == bookmarkId }

    override suspend fun insertBookmark(bookmark: Bookmark) {
        bookmarks.value = bookmarks.value + bookmark
    }

    override suspend fun updateBookmark(bookmark: Bookmark) {
        bookmarks.value = bookmarks.value.map { if (it.id == bookmark.id) bookmark else it }
    }

    override suspend fun deleteBookmark(bookmarkId: String) {
        bookmarks.value = bookmarks.value.filter { it.id != bookmarkId }
    }

    override suspend fun deleteAllBookmarksForBook(bookId: String) {
        bookmarks.value = bookmarks.value.filter { it.bookId != bookId }
    }

    override suspend fun getBookmarkCountForBook(bookId: String): Int =
        bookmarks.value.count { it.bookId == bookId }

    fun setBookmarks(bookmarkList: List<Bookmark>) {
        bookmarks.value = bookmarkList
    }

    fun clearBookmarks() {
        bookmarks.value = emptyList()
    }
}

class FakeSettingsRepository : SettingsRepository {

    private val settings = MutableStateFlow(ReaderSettings())

    override val fontSize = settings.map { it.fontSize }
    override val backgroundColor = settings.map { it.backgroundColor }
    override val textColor = settings.map { it.textColor }
    override val fontFamily = settings.map { it.fontFamily }
    override val brightness = settings.map { it.brightness }
    override val locale = settings.map { it.locale }
    override val darkMode = settings.map { it.darkMode }
    override val orientationPortrait = settings.map { it.orientationPortrait }
    override val lineSpacing = settings.map { it.lineSpacing }
    override val themeName = settings.map { it.themeName }

    override suspend fun setFontSize(size: Int) {
        settings.value = settings.value.copy(fontSize = size)
    }

    override suspend fun setBackgroundColor(color: String) {
        settings.value = settings.value.copy(backgroundColor = color)
    }

    override suspend fun setTextColor(color: String) {
        settings.value = settings.value.copy(textColor = color)
    }

    override suspend fun setFontFamily(fontFamily: String) {
        settings.value = settings.value.copy(fontFamily = fontFamily)
    }

    override suspend fun setBrightness(brightness: Int) {
        settings.value = settings.value.copy(brightness = brightness)
    }

    override suspend fun setLocale(locale: String) {
        settings.value = settings.value.copy(locale = locale)
    }

    override suspend fun setDarkMode(enabled: Boolean) {
        settings.value = settings.value.copy(darkMode = enabled)
    }

    override suspend fun setOrientationPortrait(enabled: Boolean) {
        settings.value = settings.value.copy(orientationPortrait = enabled)
    }

    override suspend fun setLineSpacing(spacing: Int) {
        settings.value = settings.value.copy(lineSpacing = spacing)
    }

    override suspend fun setThemeName(themeName: String) {
        settings.value = settings.value.copy(themeName = themeName)
    }

    override suspend fun clearAll() {
        settings.value = ReaderSettings()
    }

    fun setSettings(newSettings: ReaderSettings) {
        settings.value = newSettings
    }
}
