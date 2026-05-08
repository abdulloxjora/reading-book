package com.example.readingbook.ui.search

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.readingbook.data.Book
import com.example.readingbook.data.repository.BookRepository
import com.example.readingbook.util.Resource
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SearchViewModel(private val repository: BookRepository) : ViewModel() {

    private val _books = MutableLiveData<List<Book>>(emptyList())
    val books: LiveData<List<Book>> = _books

    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    private val _hasSearched = MutableLiveData<Boolean>(false)
    val hasSearched: LiveData<Boolean> = _hasSearched

    private var searchJob: Job? = null

    /**
     * Qidiruv funksiyasi - debounce bilan (foydalanuvchi yozishni to'xtatgandan keyin so'rov yuboriladi).
     */
    fun searchBooks(query: String) {
        searchJob?.cancel()

        if (query.isBlank()) {
            _books.value = emptyList()
            _hasSearched.value = false
            return
        }

        searchJob = viewModelScope.launch {
            delay(500) // 500ms kutamiz - foydalanuvchi yozayotganini tekshirish uchun
            _isLoading.value = true
            _hasSearched.value = true

            when (val result = repository.searchBooks(query)) {
                is Resource.Success -> {
                    _books.value = result.data
                    _isLoading.value = false
                }
                is Resource.Error -> {
                    _errorMessage.value = result.message
                    _books.value = emptyList()
                    _isLoading.value = false
                }
                is Resource.Loading -> {
                    _isLoading.value = true
                }
            }
        }
    }
}

class SearchViewModelFactory(private val repository: BookRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SearchViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SearchViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}