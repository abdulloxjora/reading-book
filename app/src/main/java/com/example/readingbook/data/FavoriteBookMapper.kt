package com.example.readingbook.data

import com.example.readingbook.data.local.entity.FavoriteBookEntity

/**
 * Book (UI modeli) <-> FavoriteBookEntity (DB modeli) o'zaro konvertatsiyasi
 */

// Book → FavoriteBookEntity (bazaga saqlash uchun)
fun Book.toFavoriteEntity(): FavoriteBookEntity {
    return FavoriteBookEntity(
        id = this.id,
        title = this.title,
        authors = this.authors,
        publisher = this.publisher,
        publishedDate = this.publishedDate,
        description = this.description,
        pageCount = this.pageCount,
        categories = this.categories,
        rating = this.rating,
        language = this.language,
        thumbnail = this.thumbnail,
        previewLink = this.previewLink
    )
}

// FavoriteBookEntity → Book (UI da ko'rsatish uchun)
fun FavoriteBookEntity.toBook(): Book {
    return Book(
        id = this.id,
        title = this.title,
        authors = this.authors,
        publisher = this.publisher,
        publishedDate = this.publishedDate,
        description = this.description,
        pageCount = this.pageCount,
        categories = this.categories,
        rating = this.rating,
        language = this.language,
        thumbnail = this.thumbnail,
        previewLink = this.previewLink
    )
}