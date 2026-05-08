package com.example.readingbook.data.repository

import androidx.lifecycle.LiveData
import com.example.readingbook.data.Book
import com.example.readingbook.data.local.dao.FavoriteBookDao
import com.example.readingbook.data.local.entity.FavoriteBookEntity
import com.example.readingbook.data.remote.api.BookApiService
import com.example.readingbook.data.toBook
import com.example.readingbook.data.toFavoriteEntity
import com.example.readingbook.util.Resource

/**
 * Repository - API va Database o'rtasidagi vositachi qatlam.
 * ViewModel faqat shu klass bilan ishlaydi.
 */
class BookRepository(
    private val apiService: BookApiService,
    private val favoriteDao: FavoriteBookDao
) {

    // ==================== REMOTE (API) FUNKSIYALARI ====================

    /**
     * Kitoblarni internetdan qidirish.
     */
    suspend fun searchBooks(query: String): Resource<List<Book>> {
        return try {
            val response = apiService.searchBooks(query)
            val books = response.items?.map { it.toBook() } ?: emptyList()
            Resource.Success(books)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Noma'lum xatolik yuz berdi")
        }
    }

    /**
     * Bosh sahifa uchun mashhur kitoblarni olish (turli kategoriyalar).
     */
    suspend fun getPopularBooks(): Resource<List<Book>> {
        return try {
            val response = apiService.searchBooks("bestseller", maxResults = 30)
            val books = response.items?.map { it.toBook() } ?: emptyList()
            Resource.Success(books)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Kitoblarni yuklashda xatolik")
        }
    }

    /**
     * Bitta kitobning to'liq ma'lumotlarini olish.
     */
    suspend fun getBookById(id: String): Resource<Book> {
        return try {
            val bookItem = apiService.getBookById(id)
            Resource.Success(bookItem.toBook())
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Kitob ma'lumotlarini olishda xatolik")
        }
    }

    // ==================== LOCAL (SQLite) FUNKSIYALARI ====================

    /**
     * Barcha sevimli kitoblarni olish (LiveData orqali avtomatik yangilanadi).
     */
    fun getAllFavorites(): LiveData<List<FavoriteBookEntity>> {
        return favoriteDao.getAllFavorites()
    }

    /**
     * Kitobni sevimlilarga qo'shish.
     */
    suspend fun addToFavorites(book: Book) {
        favoriteDao.insertFavorite(book.toFavoriteEntity())
    }

    /**
     * Kitobni sevimlilardan olib tashlash.
     */
    suspend fun removeFromFavorites(bookId: String) {
        favoriteDao.deleteFavoriteById(bookId)
    }

    /**
     * Kitob sevimli ro'yxatda bormi tekshirish.
     */
    fun isFavorite(bookId: String): LiveData<Boolean> {
        return favoriteDao.isFavorite(bookId)
    }

    /**
     * Sevimlilar sonini olish.
     */
    fun getFavoritesCount(): LiveData<Int> {
        return favoriteDao.getFavoritesCount()
    }

    /**
     * Sevimlilar ichidan qidirish.
     */
    fun searchFavorites(query: String): LiveData<List<FavoriteBookEntity>> {
        return favoriteDao.searchFavorites(query)
    }
}