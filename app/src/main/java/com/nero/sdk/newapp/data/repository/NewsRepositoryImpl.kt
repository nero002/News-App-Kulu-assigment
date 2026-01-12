package com.nero.sdk.newapp.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.nero.sdk.newapp.data.local.BookmarkDao
import com.nero.sdk.newapp.data.local.toBookmarkEntity
import com.nero.sdk.newapp.data.local.toDomain
import com.nero.sdk.newapp.data.network.NewsRemoteDataSource
import com.nero.sdk.newapp.data.paging.NewsPagingSource
import com.nero.sdk.newapp.domain.model.Article
import com.nero.sdk.newapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NewsRepositoryImpl(
    private val remoteDataSource: NewsRemoteDataSource,
    private val bookmarkDao: BookmarkDao
) : NewsRepository {
    override fun getPagedArticles(query: String): Pager<Int, Article> {
        return Pager(
            config = PagingConfig(
                pageSize = DEFAULT_PAGE_SIZE,
                enablePlaceholders = false,
                prefetchDistance = 2
            ),
            pagingSourceFactory = { NewsPagingSource(remoteDataSource, query) }
        )
    }

    override fun observeBookmarks(): Flow<List<Article>> {
        return bookmarkDao.observeBookmarks().map { items -> items.map { it.toDomain() } }
    }

    override fun observeBookmarkedUrls(): Flow<Set<String>> {
        return bookmarkDao.observeBookmarkedUrls().map { urls -> urls.toSet() }
    }

    override suspend fun toggleBookmark(article: Article): Boolean {
        val isBookmarked = bookmarkDao.isBookmarked(article.url) > 0
        return if (isBookmarked) {
            bookmarkDao.deleteByUrl(article.url)
            false
        } else {
            bookmarkDao.insertBookmark(article.toBookmarkEntity(System.currentTimeMillis()))
            true
        }
    }

    override suspend fun isBookmarked(url: String): Boolean {
        return bookmarkDao.isBookmarked(url) > 0
    }

    override suspend fun getBookmark(url: String): Article? {
        return bookmarkDao.getBookmark(url)?.toDomain()
    }

    companion object {
        private const val DEFAULT_PAGE_SIZE = 20
    }
}
