package com.example.readingbook.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * SQLite bazasidagi "favorite_books" jadvalini ifodalovchi entity.
 * Har bir maydoni - jadvaldagi ustunni bildiradi.
 */
@Entity(tableName = "favorite_books")
data class FavoriteBookEntity(
    @PrimaryKey
    val id: String,            // Kitobning unikal ID si (Google Books API dan)
    val title: String,         // Kitob nomi
    val authors: String,       // Mualliflar
    val publisher: String,     // Nashriyot
    val publishedDate: String, // Nashr sanasi
    val description: String,   // Tavsif
    val pageCount: Int,        // Sahifalar soni
    val categories: String,    // Kategoriyalar
    val rating: Double,        // Reyting
    val language: String,      // Til
    val thumbnail: String,     // Rasm URL i
    val previewLink: String,   // Ko'rib chiqish havolasi
    val addedDate: Long = System.currentTimeMillis() // Qo'shilgan sanasi
)