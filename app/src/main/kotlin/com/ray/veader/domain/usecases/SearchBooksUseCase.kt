package com.ray.veader.domain.usecases

import com.ray.veader.domain.models.Book
import com.ray.veader.domain.repositories.BookRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchBooksUseCase @Inject constructor(
    private val bookRepository: BookRepository
) {
    operator fun invoke(query: String): Flow<List<Book>> {
        return bookRepository.searchBooks(query)
    }
}
