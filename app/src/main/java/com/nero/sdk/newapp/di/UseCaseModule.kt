package com.nero.sdk.newapp.di

import com.nero.sdk.newapp.domain.repository.NewsRepository
import com.nero.sdk.newapp.domain.usecase.GetBookmarkUseCase
import com.nero.sdk.newapp.domain.usecase.GetPagedNewsUseCase
import com.nero.sdk.newapp.domain.usecase.IsBookmarkedUseCase
import com.nero.sdk.newapp.domain.usecase.NewsUseCases
import com.nero.sdk.newapp.domain.usecase.ObserveBookmarkedUrlsUseCase
import com.nero.sdk.newapp.domain.usecase.ObserveBookmarksUseCase
import com.nero.sdk.newapp.domain.usecase.ToggleBookmarkUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    @Provides
    @Singleton
    fun provideNewsUseCases(repository: NewsRepository): NewsUseCases {
        return NewsUseCases(
            getPagedNews = GetPagedNewsUseCase(repository),
            observeBookmarks = ObserveBookmarksUseCase(repository),
            observeBookmarkedUrls = ObserveBookmarkedUrlsUseCase(repository),
            toggleBookmark = ToggleBookmarkUseCase(repository),
            isBookmarked = IsBookmarkedUseCase(repository),
            getBookmark = GetBookmarkUseCase(repository)
        )
    }
}
