package com.example.readingbook.data.remote.api

import com.example.readingbook.data.remote.dto.BookResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Google Books API bilan bog'lanish uchun Retrofit interfeysi.
 * Base URL: https://www.googleapis.com/books/v1/
 */
interface BookApiService {

    /**
     * Kitoblarni qidirish.
     * @param query - qidiruv so'zi (masalan, "android", "harry potter")
     * @param maxResults - qaytariladigan kitoblar soni (max 40)
     * @param startIndex - qaysi indeksdan boshlab (paginatsiya uchun)
     */
    @GET("volumes")
    suspend fun searchBooks(
        @Query("q") query: String,
        @Query("maxResults") maxResults: Int = 20,
        @Query("startIndex") startIndex: Int = 0
    ): BookResponse

    /**
     * Bitta kitobning to'liq ma'lumotlarini olish.
     */
    @GET("volumes/{id}")
    suspend fun getBookById(
        @retrofit2.http.Path("id") id: String
    ): com.example.readingbook.data.remote.dto.BookItem
}