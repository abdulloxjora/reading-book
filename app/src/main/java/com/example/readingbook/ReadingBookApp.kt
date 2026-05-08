package com.example.readingbook

import android.app.Application
import com.example.readingbook.data.local.AppDatabase
import com.example.readingbook.data.remote.RetrofitClient
import com.example.readingbook.data.repository.BookRepository

/**
 * Ilovaning Application klassi.
 * Bu yerda Database va Repository singleton'lari yaratiladi.
 */
class ReadingBookApp : Application() {

    // Lazy initialization - kerak bo'lganda yaratiladi
    private val database by lazy { AppDatabase.getDatabase(this) }

    val repository by lazy {
        BookRepository(
            apiService = RetrofitClient.apiService,
            favoriteDao = database.favoriteBookDao()
        )
    }
}