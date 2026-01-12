package com.nero.sdk.newapp.ui.screens.feed

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.nero.sdk.newapp.ui.components.ArticleCard
import com.nero.sdk.newapp.ui.components.EmptyState
import com.nero.sdk.newapp.ui.components.ErrorState
import com.nero.sdk.newapp.ui.components.LoadingState
import com.nero.sdk.newapp.ui.model.ArticleUi
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Search

@Composable
fun FeedRoute(
    onOpenArticle: (ArticleUi) -> Unit,
    viewModel: FeedViewModel = hiltViewModel()
) {
    val query by viewModel.query.collectAsState()
    val articles = viewModel.articles.collectAsLazyPagingItems()

    FeedScreen(
        query = query,
        onQueryChange = viewModel::updateQuery,
        articles = articles,
        onToggleBookmark = viewModel::toggleBookmark,
        onOpenArticle = onOpenArticle
    )
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun FeedScreen(
    query: String,
    onQueryChange: (String) -> Unit,
    articles: androidx.paging.compose.LazyPagingItems<ArticleUi>,
    onToggleBookmark: (ArticleUi) -> Unit,
    onOpenArticle: (ArticleUi) -> Unit
) {
    val isRefreshing = articles.loadState.refresh is LoadState.Loading
    val pullRefreshState = rememberPullRefreshState(
        refreshing = isRefreshing,
        onRefresh = { articles.refresh() }
    )

    Scaffold(
        topBar = {
            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
                Text(
                    text = "Top stories",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    placeholder = { Text(text = "Search news") },
                    singleLine = true,
                    leadingIcon = {
                        Icon(imageVector = Icons.Outlined.Search, contentDescription = null)
                    },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { onQueryChange("") }) {
                                Icon(
                                    imageVector = Icons.Outlined.Close,
                                    contentDescription = null
                                )
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .pullRefresh(pullRefreshState)
        ) {
            val refreshState = articles.loadState.refresh
            when {
                refreshState is LoadState.Loading && articles.itemCount == 0 -> {
                    LoadingState(message = if (query.isBlank()) "Loading headlines..." else "Searching...")
                }
                refreshState is LoadState.Error && articles.itemCount == 0 -> {
                    ErrorState(
                        message = refreshState.error.localizedMessage ?: "Something went wrong",
                        onRetry = { articles.retry() }
                    )
                }
                articles.itemCount == 0 -> {
                    EmptyState(
                        message = if (query.isBlank()) {
                            "No articles available yet."
                        } else {
                            "No results for \"$query\"."
                        }
                    )
                }
                else -> {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(count = articles.itemCount) { index ->
                            val article = articles[index] ?: return@items
                            ArticleCard(
                                article = article,
                                onClick = { onOpenArticle(article) },
                                onToggleBookmark = { onToggleBookmark(article) }
                            )
                        }

                        when (val appendState = articles.loadState.append) {
                            is LoadState.Loading -> {
                                item {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        androidx.compose.material3.CircularProgressIndicator()
                                    }
                                }
                            }
                            is LoadState.Error -> {
                                item {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = appendState.error.localizedMessage
                                                ?: "Could not load more articles",
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        androidx.compose.material3.Button(onClick = { articles.retry() }) {
                                            Text(text = "Retry")
                                        }
                                    }
                                }
                            }
                            else -> Unit
                        }
                    }
                }
            }

            PullRefreshIndicator(
                refreshing = isRefreshing,
                state = pullRefreshState,
                modifier = Modifier.align(Alignment.TopCenter)
            )
        }
    }
}
