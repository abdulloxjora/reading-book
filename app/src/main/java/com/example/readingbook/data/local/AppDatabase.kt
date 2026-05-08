package com.example.readingbook.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.readingbook.data.local.dao.FavoriteBookDao
import com.example.readingbook.data.local.entity.FavoriteBookEntity

/**
 * Room ma'lumotlar bazasi - SQLite ustida ishlaydi.
 * Singleton pattern bilan butun ilova davomida bitta nusxa ishlaydi.
 */
@Database(
    entities = [FavoriteBookEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun favoriteBookDao(): FavoriteBookDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        private const val DATABASE_NAME = "reading_book_database.db"

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    DATABASE_NAME
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}