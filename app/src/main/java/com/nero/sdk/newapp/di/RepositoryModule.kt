package com.nero.sdk.newapp.di

import com.nero.sdk.newapp.data.local.BookmarkDao
import com.nero.sdk.newapp.data.network.NewsRemoteDataSource
import com.nero.sdk.newapp.data.repository.NewsRepositoryImpl
import com.nero.sdk.newapp.domain.repository.NewsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideNewsRepository(
        remoteDataSource: NewsRemoteDataSource,
        bookmarkDao: BookmarkDao
    ): NewsRepository {
        return NewsRepositoryImpl(remoteDataSource, bookmarkDao)
    }
}
