package com.nero.sdk.newapp.ui.screens.bookmarks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nero.sdk.newapp.domain.usecase.NewsUseCases
import com.nero.sdk.newapp.ui.model.ArticleUi
import com.nero.sdk.newapp.ui.model.toDomain
import com.nero.sdk.newapp.ui.model.toUi
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class BookmarksViewModel @Inject constructor(
    private val useCases: NewsUseCases
) : ViewModel() {
    val bookmarks: StateFlow<List<ArticleUi>> = useCases.observeBookmarks()
        .map { items -> items.map { it.toUi(isBookmarked = true) } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun toggleBookmark(article: ArticleUi) {
        viewModelScope.launch {
            useCases.toggleBookmark(article.toDomain())
        }
    }
}
