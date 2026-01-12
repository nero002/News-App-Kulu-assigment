package com.nero.sdk.newapp.domain.usecase

import com.nero.sdk.newapp.domain.repository.NewsRepository

class IsBookmarkedUseCase(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(url: String): Boolean = repository.isBookmarked(url)
}
