package com.nero.sdk.newapp.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.nero.sdk.newapp.data.network.NetworkResult
import com.nero.sdk.newapp.data.network.NewsRemoteDataSource
import com.nero.sdk.newapp.domain.model.Article

class NewsPagingSource(
    private val remoteDataSource: NewsRemoteDataSource,
    private val query: String
) : PagingSource<Int, Article>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Article> {
        val page = params.key ?: 1
        val pageSize = params.loadSize.coerceAtMost(MAX_PAGE_SIZE)
        return when (val result = remoteDataSource.fetchArticles(query, page, pageSize)) {
            is NetworkResult.Success -> {
                val totalResults = result.data.totalResults
                val nextKey = if (page * pageSize >= totalResults) null else page + 1
                LoadResult.Page(
                    data = result.data.articles,
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = nextKey
                )
            }
            is NetworkResult.Error -> {
                val throwable = result.throwable ?: IllegalStateException(result.message)
                LoadResult.Error(throwable)
            }
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Article>): Int? {
        val anchor = state.anchorPosition ?: return null
        val anchorPage = state.closestPageToPosition(anchor)
        return anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
    }

    companion object {
        private const val MAX_PAGE_SIZE = 20
    }
}
