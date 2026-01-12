package com.nero.sdk.newapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.nero.sdk.newapp.domain.model.Article

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val url: String,
    val title: String,
    val description: String?,
    val content: String?,
    val imageUrl: String?,
    val source: String?,
    val publishedAt: String?,
    val savedAt: Long
)

fun BookmarkEntity.toDomain(): Article = Article(
    title = title,
    description = description,
    content = content,
    url = url,
    imageUrl = imageUrl,
    source = source,
    publishedAt = publishedAt
)

fun Article.toBookmarkEntity(savedAt: Long): BookmarkEntity = BookmarkEntity(
    url = url,
    title = title,
    description = description,
    content = content,
    imageUrl = imageUrl,
    source = source,
    publishedAt = publishedAt,
    savedAt = savedAt
)
