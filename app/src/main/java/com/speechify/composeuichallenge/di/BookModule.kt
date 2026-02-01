package com.speechify.composeuichallenge.di

import com.speechify.composeuichallenge.repository.BooksRepository
import com.speechify.composeuichallenge.repository.BooksRepositoryImpl
import com.speechify.composeuichallenge.ui.ViewModel
import com.speechify.composeuichallenge.ui.ViewmodelImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface BookModule {

    @Binds
    fun bindBooksRepository(
        implementation: BooksRepositoryImpl
    ): BooksRepository

    @Binds
    fun bindViewModel(
        booksRepository: BooksRepository,
        implementation: ViewmodelImpl
    ): ViewModel
}
