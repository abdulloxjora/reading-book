package com.example.readingbook.data

/**
 * Ilovaning UI qatlamida ishlatiladigan soddalashtirilgan kitob modeli.
 * API javobidan kerakli ma'lumotlarni olib, qulay ko'rinishda saqlaydi.
 */
data class Book(
    val id: String,
    val title: String,
    val authors: String,
    val publisher: String,
    val publishedDate: String,
    val description: String,
    val pageCount: Int,
    val categories: String,
    val rating: Double,
    val language: String,
    val thumbnail: String,
    val previewLink: String
)