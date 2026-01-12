package com.nero.sdk.newapp.domain.usecase

import com.nero.sdk.newapp.domain.model.Article
import com.nero.sdk.newapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class ObserveBookmarksUseCase(
    private val repository: NewsRepository
) {
    operator fun invoke(): Flow<List<Article>> = repository.observeBookmarks()
}
