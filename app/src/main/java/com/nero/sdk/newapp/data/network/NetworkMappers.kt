package com.nero.sdk.newapp.data.network

import com.nero.sdk.newapp.domain.model.Article

fun NetworkArticle.toDomainOrNull(): Article? {
    val articleUrl = url?.trim().orEmpty()
    val articleTitle = title?.trim().orEmpty()
    if (articleUrl.isEmpty() || articleTitle.isEmpty()) {
        return null
    }
    return Article(
        title = articleTitle,
        description = description?.trim(),
        content = content?.trim(),
        url = articleUrl,
        imageUrl = urlToImage?.trim(),
        source = source?.name?.trim(),
        publishedAt = publishedAt?.trim()
    )
}
