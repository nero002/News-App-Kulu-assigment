package com.nero.sdk.newapp.domain.usecase

import com.nero.sdk.newapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class ObserveBookmarkedUrlsUseCase(
    private val repository: NewsRepository
) {
    operator fun invoke(): Flow<Set<String>> = repository.observeBookmarkedUrls()
}
