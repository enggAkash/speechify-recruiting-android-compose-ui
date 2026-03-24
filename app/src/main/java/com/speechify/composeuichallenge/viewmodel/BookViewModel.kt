package com.speechify.composeuichallenge.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.speechify.composeuichallenge.data.Book
import com.speechify.composeuichallenge.repository.BooksRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookViewModel @Inject constructor(val bookRepository: BooksRepository) : ViewModel() {

    private val _query = MutableStateFlow("")
    var query = _query.asStateFlow()

    var books: MutableStateFlow<List<Book>> = MutableStateFlow<List<Book>>(emptyList())

    init {
        viewModelScope.launch {
            books = MutableStateFlow<List<Book>>(bookRepository.getBooks())
        }
    }

    fun filterBooks() {
        viewModelScope.launch {
            val currentQuery = _query.value

            val booksFromRepo = bookRepository.getBooks()

            books.value = if (currentQuery.isBlank()) {
                booksFromRepo
            } else {
                booksFromRepo.filter { it.name.contains(currentQuery, true) }
            }
        }
    }

    suspend fun getBookById(id: String): Book? {
        return bookRepository.getBook(id)
    }

    fun setQuery(query: String) {
        _query.value = query
        filterBooks()
    }

}