package com.ray.veader.domain.usecases

import com.ray.veader.domain.models.Book
import com.ray.veader.domain.repositories.BookRepository
import javax.inject.Inject

class GetBookDetailsUseCase @Inject constructor(
    private val bookRepository: BookRepository
) {
    suspend operator fun invoke(bookId: String): Book? {
        return bookRepository.getBookById(bookId)
    }
}
