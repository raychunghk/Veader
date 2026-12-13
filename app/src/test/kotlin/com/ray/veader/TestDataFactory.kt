package com.ray.veader

import com.ray.veader.domain.models.Book
import com.ray.veader.domain.models.Bookmark
import com.ray.veader.domain.models.Catalog
import com.ray.veader.domain.models.FileType
import com.ray.veader.domain.models.ReaderSettings
import java.util.UUID

/**
 * Test data factory for creating mock data in tests.
 */
object TestDataFactory {

    /**
     * Create a test book with default values
     */
    fun createBook(
        id: String = UUID.randomUUID().toString(),
        title: String = "Test Book",
        author: String? = "Test Author",
        filePath: String = "/path/to/book.epub",
        fileType: FileType = FileType.EPUB,
        catalogId: String? = null,
        wordCount: Int = 10000,
        language: String = "en",
        createdDate: Long = System.currentTimeMillis(),
        lastReadDate: Long? = null,
        isFavorite: Boolean = false
    ): Book = Book(
        id = id,
        title = title,
        author = author,
        filePath = filePath,
        fileType = fileType,
        catalogId = catalogId,
        wordCount = wordCount,
        language = language,
        createdDate = createdDate,
        lastReadDate = lastReadDate,
        isFavorite = isFavorite
    )

    /**
     * Create a list of test books
     */
    fun createBookList(count: Int = 5): List<Book> =
        (1..count).map { createBook(title = "Test Book $it") }

    /**
     * Create a test bookmark with default values
     */
    fun createBookmark(
        id: String = UUID.randomUUID().toString(),
        bookId: String = "test-book-id",
        chapterId: String? = "chapter-1",
        pageNumber: Int = 1,
        position: Int = 100,
        timestamp: Long = System.currentTimeMillis(),
        userNotes: String? = null
    ): Bookmark = Bookmark(
        id = id,
        bookId = bookId,
        chapterId = chapterId,
        pageNumber = pageNumber,
        position = position,
        timestamp = timestamp,
        userNotes = userNotes
    )

    /**
     * Create a list of test bookmarks
     */
    fun createBookmarkList(count: Int = 3): List<Bookmark> =
        (1..count).map { createBookmark(position = it * 100) }

    /**
     * Create a test catalog with default values
     */
    fun createCatalog(
        id: String = UUID.randomUUID().toString(),
        name: String = "Test Catalog",
        description: String? = "Test description",
        createdDate: Long = System.currentTimeMillis(),
        isUserDefined: Boolean = true
    ): Catalog = Catalog(
        id = id,
        name = name,
        description = description,
        createdDate = createdDate,
        isUserDefined = isUserDefined
    )

    /**
     * Create a test ReaderSettings with default values
     */
    fun createReaderSettings(
        fontSize: Int = 16,
        backgroundColor: String = "#FFFFFF",
        textColor: String = "#000000",
        fontFamily: String = "default",
        brightness: Int = 100,
        locale: String = "en",
        darkMode: Boolean = false,
        orientationPortrait: Boolean = true,
        lineSpacing: Int = 1,
        themeName: String = "default"
    ): ReaderSettings = ReaderSettings(
        fontSize = fontSize,
        backgroundColor = backgroundColor,
        textColor = textColor,
        fontFamily = fontFamily,
        brightness = brightness,
        locale = locale,
        darkMode = darkMode,
        orientationPortrait = orientationPortrait,
        lineSpacing = lineSpacing,
        themeName = themeName
    )
}
