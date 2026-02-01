package com.speechify.composeuichallenge.ui

import com.speechify.composeuichallenge.repository.BooksRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class ViewmodelImpl @Inject constructor(
    private val bookRepository: BooksRepository
) : ViewModel {
    private val _route = MutableStateFlow<ViewModel.Route>(ViewModel.Route.Loading)
    override val route: StateFlow<ViewModel.Route> = _route

    override suspend fun getBooks() {
        _route.emit(ViewModel.Route.Loading)
        _route.emit(ViewModel.Route.BookList(bookList = bookRepository.getBooks()))
    }

    override suspend fun getBookDetails(bookId: String) {
        _route.emit(ViewModel.Route.Loading)
        _route.emit(ViewModel.Route.BookDetail(bookRepository.getBook(bookId)))
    }

    override suspend fun searchBook(search: String) {
        _route.emit(ViewModel.Route.Loading)
        _route.emit(ViewModel.Route.BookList(bookList = bookRepository.searchBook(search)))
    }
}
