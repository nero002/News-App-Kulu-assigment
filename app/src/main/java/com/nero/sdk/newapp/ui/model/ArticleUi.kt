package com.nero.sdk.newapp.ui.model

import android.os.Parcelable
import com.nero.sdk.newapp.domain.model.Article
import com.nero.sdk.newapp.ui.util.DateFormatter
import kotlinx.parcelize.Parcelize

@Parcelize
data class ArticleUi(
    val title: String,
    val description: String?,
    val content: String?,
    val url: String,
    val imageUrl: String?,
    val source: String?,
    val publishedAt: String?,
    val displayDate: String,
    val isBookmarked: Boolean
) : Parcelable

fun Article.toUi(isBookmarked: Boolean): ArticleUi {
    return ArticleUi(
        title = title,
        description = description,
        content = content,
        url = url,
        imageUrl = imageUrl,
        source = source,
        publishedAt = publishedAt,
        displayDate = DateFormatter.format(publishedAt),
        isBookmarked = isBookmarked
    )
}

fun ArticleUi.toDomain(): Article {
    return Article(
        title = title,
        description = description,
        content = content,
        url = url,
        imageUrl = imageUrl,
        source = source,
        publishedAt = publishedAt
    )
}
