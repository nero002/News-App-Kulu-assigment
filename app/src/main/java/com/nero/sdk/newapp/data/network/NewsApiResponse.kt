package com.nero.sdk.newapp.data.network

import com.squareup.moshi.Json
data class NewsApiResponse(
    val status: String,
    val totalResults: Int,
    val articles: List<NetworkArticle>
)

data class NetworkArticle(
    val title: String?,
    val description: String?,
    val content: String?,
    val url: String?,
    @Json(name = "urlToImage") val urlToImage: String?,
    @Json(name = "publishedAt") val publishedAt: String?,
    val source: NetworkSource?
)

data class NetworkSource(
    val name: String?
)
