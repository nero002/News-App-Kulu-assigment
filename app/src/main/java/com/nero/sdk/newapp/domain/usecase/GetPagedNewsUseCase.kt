package com.nero.sdk.newapp.domain.usecase

import androidx.paging.Pager
import com.nero.sdk.newapp.domain.model.Article
import com.nero.sdk.newapp.domain.repository.NewsRepository

class GetPagedNewsUseCase(
    private val repository: NewsRepository
) {
    operator fun invoke(query: String): Pager<Int, Article> = repository.getPagedArticles(query)
}
