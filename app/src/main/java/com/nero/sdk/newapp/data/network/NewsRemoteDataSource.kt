package com.nero.sdk.newapp.data.network

import com.nero.sdk.newapp.domain.model.PagedArticles
import java.io.IOException

class NewsRemoteDataSource(
    private val apiService: NewsApiService,
    private val apiKey: String
) {
    suspend fun fetchArticles(
        query: String,
        page: Int,
        pageSize: Int
    ): NetworkResult<PagedArticles> {
        if (apiKey.isBlank()) {
            return NetworkResult.Error("Missing NEWS_API_KEY in local.properties")
        }
        return safeApiCall {
            if (query.isBlank()) {
                apiService.getTopHeadlines(
                    country = "us",
                    page = page,
                    pageSize = pageSize,
                    apiKey = apiKey
                )
            } else {
                apiService.searchNews(
                    query = query,
                    page = page,
                    pageSize = pageSize,
                    apiKey = apiKey
                )
            }
        }
    }

    private suspend fun safeApiCall(block: suspend () -> NewsApiResponse): NetworkResult<PagedArticles> {
        return try {
            val response = block()
            if (response.status != "ok") {
                NetworkResult.Error("API error: ${response.status}")
            } else {
                val articles = response.articles.mapNotNull { it.toDomainOrNull() }
                NetworkResult.Success(
                    PagedArticles(
                        articles = articles,
                        totalResults = response.totalResults
                    )
                )
            }
        } catch (exception: IOException) {
            NetworkResult.Error("Network error", exception)
        } catch (exception: Exception) {
            NetworkResult.Error("Unexpected error", exception)
        }
    }
}
