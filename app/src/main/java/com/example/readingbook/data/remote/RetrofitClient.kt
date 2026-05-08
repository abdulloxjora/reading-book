package com.example.readingbook.data.remote

import com.example.readingbook.data.remote.api.BookApiService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Retrofit klientini yaratuvchi singleton obyekt.
 * Butun ilova davomida bitta nusxasi ishlaydi.
 */
object RetrofitClient {

    private const val BASE_URL = "https://www.googleapis.com/books/v1/"

    // Tarmoq so'rovlarini logga yozish (debug uchun)
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    // OkHttpClient - tarmoq sozlamalari (timeout, log)
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    // Retrofit instance
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    // API service - bunga MURJAAT QILIB ishlatamiz
    val apiService: BookApiService = retrofit.create(BookApiService::class.java)
}