package com.example.readingbook.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.readingbook.data.local.entity.FavoriteBookEntity

/**
 * Sevimli kitoblar jadvali bilan ishlash uchun DAO interfeysi.
 * SQLite SQL-so'rovlari shu yerda yoziladi.
 */
@Dao
interface FavoriteBookDao {

    /**
     * Barcha sevimli kitoblarni olish (yangi qo'shilgani birinchi).
     * LiveData qaytaradi - jadval o'zgarsa avtomatik yangilanadi.
     */
    @Query("SELECT * FROM favorite_books ORDER BY addedDate DESC")
    fun getAllFavorites(): LiveData<List<FavoriteBookEntity>>

    /**
     * ID bo'yicha kitobni qidirish (kitob sevimlimi yo'qmi tekshirish uchun).
     */
    @Query("SELECT * FROM favorite_books WHERE id = :bookId LIMIT 1")
    suspend fun getFavoriteById(bookId: String): FavoriteBookEntity?

    /**
     * Kitob sevimlimi yo'qmi tekshirish (LiveData orqali).
     */
    @Query("SELECT EXISTS(SELECT 1 FROM favorite_books WHERE id = :bookId)")
    fun isFavorite(bookId: String): LiveData<Boolean>

    /**
     * Yangi kitobni qo'shish. Agar shunday ID bo'lsa, almashtiriladi.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(book: FavoriteBookEntity)

    /**
     * Kitobni sevimlilardan olib tashlash.
     */
    @Query("DELETE FROM favorite_books WHERE id = :bookId")
    suspend fun deleteFavoriteById(bookId: String)

    /**
     * Sevimli kitoblar sonini olish.
     */
    @Query("SELECT COUNT(*) FROM favorite_books")
    fun getFavoritesCount(): LiveData<Int>

    /**
     * Sevimlilardan qidirish (kitob nomi yoki muallif bo'yicha).
     */
    @Query("SELECT * FROM favorite_books WHERE title LIKE '%' || :query || '%' OR authors LIKE '%' || :query || '%' ORDER BY addedDate DESC")
    fun searchFavorites(query: String): LiveData<List<FavoriteBookEntity>>
}