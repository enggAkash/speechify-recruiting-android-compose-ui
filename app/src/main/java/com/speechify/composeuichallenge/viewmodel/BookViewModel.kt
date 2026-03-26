package com.speechify.composeuichallenge.viewmodel

import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.speechify.composeuichallenge.data.Book
import com.speechify.composeuichallenge.repository.BooksRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookViewModel @Inject constructor(val bookRepository: BooksRepository) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query = _query.asStateFlow()

    private val _books: MutableStateFlow<List<Book>> = MutableStateFlow<List<Book>>(emptyList())

    val books: StateFlow<List<Book>> = combine(_query, _books) { query, books ->
        if (query.isBlank()) {
            books
        } else {
            books.filter { it.name.contains(query, true) }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            //todo add loading state
            _books.value = bookRepository.getBooks()
        }
    }

    suspend fun getBookById(id: String): Book? {
        return bookRepository.getBook(id)
    }

    fun setQuery(query: String) {
        _query.value = query
//        filterBooks()
    }

}