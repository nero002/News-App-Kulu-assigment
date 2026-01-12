package com.nero.sdk.newapp.ui.screens.bookmarks

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.nero.sdk.newapp.ui.components.ArticleCard
import com.nero.sdk.newapp.ui.components.EmptyState
import com.nero.sdk.newapp.ui.model.ArticleUi

@Composable
fun BookmarksRoute(
    onOpenArticle: (ArticleUi) -> Unit,
    viewModel: BookmarksViewModel = hiltViewModel()
) {
    val bookmarks by viewModel.bookmarks.collectAsState()
    BookmarksScreen(
        bookmarks = bookmarks,
        onToggleBookmark = viewModel::toggleBookmark,
        onOpenArticle = onOpenArticle
    )
}

@Composable
fun BookmarksScreen(
    bookmarks: List<ArticleUi>,
    onToggleBookmark: (ArticleUi) -> Unit,
    onOpenArticle: (ArticleUi) -> Unit
) {
    Scaffold(
        topBar = {
            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
                Text(text = "Bookmarks", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Saved for offline reading",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    ) { padding ->
        if (bookmarks.isEmpty()) {
            EmptyState(
                message = "No bookmarks yet.",
                modifier = Modifier.padding(padding)
            )
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {
                items(bookmarks, key = { it.url }) { article ->
                    ArticleCard(
                        article = article,
                        onClick = { onOpenArticle(article) },
                        onToggleBookmark = { onToggleBookmark(article) }
                    )
                }
            }
        }
    }
}
