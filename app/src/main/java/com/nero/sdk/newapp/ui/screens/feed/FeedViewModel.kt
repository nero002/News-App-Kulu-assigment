package com.nero.sdk.newapp.ui.screens.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import com.nero.sdk.newapp.domain.usecase.NewsUseCases
import com.nero.sdk.newapp.ui.model.ArticleUi
import com.nero.sdk.newapp.ui.model.toDomain
import com.nero.sdk.newapp.ui.model.toUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow

@HiltViewModel
class FeedViewModel @Inject constructor(
    private val useCases: NewsUseCases
) : ViewModel() {
    private val queryFlow = MutableStateFlow("")

    val query = queryFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ""
    )

    private val bookmarkedUrls = useCases.observeBookmarkedUrls()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptySet())

    @OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
    val articles: Flow<PagingData<ArticleUi>> = queryFlow
        .debounce(400)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            useCases.getPagedNews(query).flow
                .cachedIn(viewModelScope)
                .combine(bookmarkedUrls) { pagingData, urls ->
                    pagingData.map { article -> article.toUi(urls.contains(article.url)) }
                }
        }
        .cachedIn(viewModelScope)

    fun updateQuery(value: String) {
        queryFlow.update { value }
    }

    fun toggleBookmark(article: ArticleUi) {
        viewModelScope.launch {
            useCases.toggleBookmark(article.toDomain())
        }
    }
}
