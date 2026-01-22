package com.ray.veader.domain.usecases

import com.ray.veader.domain.models.Bookmark
import com.ray.veader.domain.repositories.BookmarkRepository
import javax.inject.Inject

class SaveBookmarkUseCase @Inject constructor(
    private val bookmarkRepository: BookmarkRepository
) {
    suspend operator fun invoke(bookmark: Bookmark) {
        bookmarkRepository.insertBookmark(bookmark)
    }
}
