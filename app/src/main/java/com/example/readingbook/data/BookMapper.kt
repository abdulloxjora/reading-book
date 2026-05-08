package com.example.readingbook.data

import com.example.readingbook.data.remote.dto.BookItem

/**
 * BookItem (API javobi) ni Book (UI modeli) ga aylantiruvchi extension function.
 */
fun BookItem.toBook(): Book {
    val info = this.volumeInfo
    return Book(
        id = this.id,
        title = info?.title ?: "Noma'lum kitob",
        authors = info?.authors?.joinToString(", ") ?: "Noma'lum muallif",
        publisher = info?.publisher ?: "Noma'lum nashriyot",
        publishedDate = info?.publishedDate ?: "—",
        description = info?.description ?: "Tavsif mavjud emas",
        pageCount = info?.pageCount ?: 0,
        categories = info?.categories?.joinToString(", ") ?: "Umumiy",
        rating = info?.averageRating ?: 0.0,
        language = info?.language?.uppercase() ?: "—",
        thumbnail = info?.imageLinks?.thumbnail?.replace("http://", "https://") ?: "",
        previewLink = info?.previewLink ?: ""
    )
}