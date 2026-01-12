package com.nero.sdk.newapp.domain.model

data class Article(
    val title: String,
    val description: String?,
    val content: String?,
    val url: String,
    val imageUrl: String?,
    val source: String?,
    val publishedAt: String?
)
