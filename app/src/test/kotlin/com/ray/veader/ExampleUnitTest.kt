package com.ray.veader

import org.junit.Test
import org.junit.Assert.*

class ExampleUnitTest {

    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun testBookCreation() {
        val book = com.ray.veader.domain.models.Book(
            id = "test-id",
            title = "Test Book",
            author = "Test Author",
            filePath = "/path/to/book.epub",
            fileType = com.ray.veader.domain.models.FileType.EPUB,
            catalogId = null,
            wordCount = 1000,
            language = "en",
            createdDate = System.currentTimeMillis(),
            lastReadDate = null,
            isFavorite = false
        )
        assertEquals("Test Book", book.title)
        assertEquals("Test Author", book.author)
        assertEquals(com.ray.veader.domain.models.FileType.EPUB, book.fileType)
    }

    @Test
    fun testBookmarkCreation() {
        val bookmark = com.ray.veader.domain.models.Bookmark(
            id = "bookmark-id",
            bookId = "book-id",
            chapterId = "chapter-1",
            pageNumber = 1,
            position = 100,
            timestamp = System.currentTimeMillis(),
            userNotes = "Test note"
        )
        assertEquals("bookmark-id", bookmark.id)
        assertEquals("Test note", bookmark.userNotes)
    }

    @Test
    fun testReaderSettingsDefaults() {
        val settings = com.ray.veader.domain.models.ReaderSettings()
        assertEquals(16, settings.fontSize)
        assertEquals("#FFFFFF", settings.backgroundColor)
        assertEquals("#000000", settings.textColor)
        assertFalse(settings.darkMode)
    }
}
