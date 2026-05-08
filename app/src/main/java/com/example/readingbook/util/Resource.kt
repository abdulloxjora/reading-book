package com.example.readingbook.util

/**
 * Tarmoq so'rovi natijasini o'rab beruvchi sealed class.
 * UI ga yuklash, muvaffaqiyat va xato holatlarini ko'rsatish uchun.
 */
sealed class Resource<out T> {
    data class Success<out T>(val data: T) : Resource<T>()
    data class Error(val message: String) : Resource<Nothing>()
    data object Loading : Resource<Nothing>()
}