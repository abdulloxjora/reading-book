package com.example.readingbook.ui.detail

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.readingbook.data.Book
import com.example.readingbook.data.repository.BookRepository
import com.example.readingbook.util.Resource
import kotlinx.coroutines.launch

class BookDetailViewModel(private val repository: BookRepository) : ViewModel() {

    private val _book = MutableLiveData<Book?>()
    val book: LiveData<Book?> = _book

    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    fun loadBook(id: String) {
        viewModelScope.launch {
            _isLoading.value = true
            when (val result = repository.getBookById(id)) {
                is Resource.Success -> {
                    _book.value = result.data
                    _isLoading.value = false
                }
                is Resource.Error -> {
                    _errorMessage.value = result.message
                    _isLoading.value = false
                }
                is Resource.Loading -> {
                    _isLoading.value = true
                }
            }
        }
    }

    fun isFavorite(bookId: String): LiveData<Boolean> {
        return repository.isFavorite(bookId)
    }

    fun addToFavorites(book: Book) {
        viewModelScope.launch {
            repository.addToFavorites(book)
        }
    }

    fun removeFromFavorites(bookId: String) {
        viewModelScope.launch {
            repository.removeFromFavorites(bookId)
        }
    }
}

class BookDetailViewModelFactory(private val repository: BookRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BookDetailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BookDetailViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}