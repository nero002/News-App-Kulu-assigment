package com.nero.sdk.newapp.domain.usecase

import com.nero.sdk.newapp.domain.model.Article
import com.nero.sdk.newapp.domain.repository.NewsRepository

class ToggleBookmarkUseCase(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(article: Article): Boolean = repository.toggleBookmark(article)
}
