package com.speechify.composeuichallenge.ui

import com.speechify.composeuichallenge.repository.BooksRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ViewmodelImpl(
    val bookRepository: BooksRepository
) : ViewModel {
    private val _route = MutableStateFlow<ViewModel.Route>(ViewModel.Route.Loading)
    val route: StateFlow<ViewModel.Route> = _route
    override suspend fun getBooks() {
        _route.emit(ViewModel.Route.BookList(bookRepository.getBooks()))
    }

    override suspend fun getBookDetails(bookId: String) {
        _route.emit(ViewModel.Route.BookDetail(bookRepository.getBook(bookId)))
    }
}