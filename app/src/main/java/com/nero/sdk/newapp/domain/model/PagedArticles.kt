package com.nero.sdk.newapp.domain.model

data class PagedArticles(
    val articles: List<Article>,
    val totalResults: Int
)
