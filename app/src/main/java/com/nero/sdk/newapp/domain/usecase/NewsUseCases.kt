package com.nero.sdk.newapp.domain.usecase

data class NewsUseCases(
    val getPagedNews: GetPagedNewsUseCase,
    val observeBookmarks: ObserveBookmarksUseCase,
    val observeBookmarkedUrls: ObserveBookmarkedUrlsUseCase,
    val toggleBookmark: ToggleBookmarkUseCase,
    val isBookmarked: IsBookmarkedUseCase,
    val getBookmark: GetBookmarkUseCase
)
