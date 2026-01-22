package com.ray.veader.domain.usecases

import com.ray.veader.domain.models.Bookmark
import com.ray.veader.domain.repositories.BookmarkRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetReadingPositionUseCase @Inject constructor(
    private val bookmarkRepository: BookmarkRepository
) {
    operator fun invoke(bookId: String): Flow<List<Bookmark>> {
        return bookmarkRepository.getBookmarksForBook(bookId)
    }
}
