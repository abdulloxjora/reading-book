package com.example.readingbook.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.readingbook.data.Book
import com.example.readingbook.data.repository.BookRepository
import com.example.readingbook.util.Resource
import kotlinx.coroutines.launch

/**
 * Bosh sahifa uchun ViewModel.
 * Mashhur kitoblarni yuklab oladi va UI ga uzatadi.
 */
class HomeViewModel(private val repository: BookRepository) : ViewModel() {

    private val _books = MutableLiveData<List<Book>>()
    val books: LiveData<List<Book>> = _books

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    init {
        loadPopularBooks()
    }

    fun loadPopularBooks() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            when (val result = repository.getPopularBooks()) {
                is Resource.Success -> {
                    _books.value = result.data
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
}

/**
 * ViewModel uchun Factory - Repository ni constructor orqali uzatish uchun.
 */
class HomeViewModelFactory(private val repository: BookRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}