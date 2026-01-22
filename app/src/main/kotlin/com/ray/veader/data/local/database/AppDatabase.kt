package com.ray.veader.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ray.veader.data.local.database.dao.BookDao
import com.ray.veader.data.local.database.dao.BookmarkDao
import com.ray.veader.data.local.database.dao.CatalogDao
import com.ray.veader.data.local.database.entities.BookEntity
import com.ray.veader.data.local.database.entities.BookmarkEntity
import com.ray.veader.data.local.database.entities.CatalogEntity

@Database(
    entities = [
        BookEntity::class,
        BookmarkEntity::class,
        CatalogEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun bookDao(): BookDao
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun catalogDao(): CatalogDao

    companion object {
        const val DATABASE_NAME = "veader_database"
    }
}
