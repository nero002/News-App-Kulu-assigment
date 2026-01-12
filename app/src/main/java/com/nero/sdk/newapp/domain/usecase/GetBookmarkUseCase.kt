package com.nero.sdk.newapp.domain.usecase

import com.nero.sdk.newapp.domain.model.Article
import com.nero.sdk.newapp.domain.repository.NewsRepository

class GetBookmarkUseCase(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(url: String): Article? = repository.getBookmark(url)
}
