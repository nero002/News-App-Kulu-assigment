package com.nero.sdk.newapp.domain.repository

import androidx.paging.Pager
import com.nero.sdk.newapp.domain.model.Article
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    fun getPagedArticles(query: String): Pager<Int, Article>

    fun observeBookmarks(): Flow<List<Article>>

    fun observeBookmarkedUrls(): Flow<Set<String>>

    suspend fun toggleBookmark(article: Article): Boolean

    suspend fun isBookmarked(url: String): Boolean

    suspend fun getBookmark(url: String): Article?
}
