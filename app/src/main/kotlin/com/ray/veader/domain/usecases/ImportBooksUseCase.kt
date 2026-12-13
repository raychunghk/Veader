package com.ray.veader.domain.usecases

import com.ray.veader.domain.models.Book
import com.ray.veader.domain.repositories.BookRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ImportBooksUseCase @Inject constructor(
    private val bookRepository: BookRepository
) {
    suspend operator fun invoke(books: List<Book>) {
        bookRepository.insertBooks(books)
    }
}
