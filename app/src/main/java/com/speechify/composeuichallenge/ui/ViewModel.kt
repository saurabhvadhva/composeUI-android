package com.speechify.composeuichallenge.ui

import com.speechify.composeuichallenge.data.Book
import kotlinx.coroutines.flow.StateFlow

interface ViewModel {
    sealed interface Route {
        data object Loading: Route
        data class BookList(val bookList: List<Book>): Route
        data class BookDetail(val book: Book?): Route
    }

    val route: StateFlow<Route>

    suspend fun getBooks()
    suspend fun getBookDetails(bookId: String)
    suspend fun searchBook(search: String)
}