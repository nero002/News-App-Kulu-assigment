package com.nero.sdk.newapp.di

import android.content.Context
import androidx.room.Room
import com.nero.sdk.newapp.data.local.BookmarkDao
import com.nero.sdk.newapp.data.local.NewsDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): NewsDatabase {
        return Room.databaseBuilder(context, NewsDatabase::class.java, NewsDatabase.DB_NAME)
            .addMigrations(NewsDatabase.MIGRATION_1_2)
            .build()
    }

    @Provides
    fun provideBookmarkDao(database: NewsDatabase): BookmarkDao = database.bookmarkDao()
}
