package com.nero.sdk.newapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [BookmarkEntity::class],
    version = 2,
    exportSchema = true
)
abstract class NewsDatabase : RoomDatabase() {
    abstract fun bookmarkDao(): BookmarkDao

    companion object {
        const val DB_NAME = "news.db"

        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("ALTER TABLE bookmarks ADD COLUMN content TEXT")
                database.execSQL(
                    "ALTER TABLE bookmarks ADD COLUMN savedAt INTEGER NOT NULL DEFAULT 0"
                )
            }
        }
    }
}
