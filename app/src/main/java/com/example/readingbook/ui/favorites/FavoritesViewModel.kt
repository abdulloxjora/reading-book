package com.example.readingbook.ui.favorites

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.map
import com.example.readingbook.data.Book
import com.example.readingbook.data.repository.BookRepository
import com.example.readingbook.data.toBook

class FavoritesViewModel(repository: BookRepository) : ViewModel() {

    val favorites: LiveData<List<Book>> = repository.getAllFavorites().map { entities ->
        entities.map { it.toBook() }
    }
}

class FavoritesViewModelFactory(private val repository: BookRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FavoritesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FavoritesViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}