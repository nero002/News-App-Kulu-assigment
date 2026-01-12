package com.nero.sdk.newapp.ui.screens.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nero.sdk.newapp.domain.usecase.NewsUseCases
import com.nero.sdk.newapp.ui.model.ArticleUi
import com.nero.sdk.newapp.ui.model.toDomain
import com.nero.sdk.newapp.ui.model.toUi
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class DetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val useCases: NewsUseCases
) : ViewModel() {
    private val articleUrl: String = savedStateHandle[ARG_URL] ?: ""

    private val _article = MutableStateFlow<ArticleUi?>(null)
    val article: StateFlow<ArticleUi?> = _article.asStateFlow()

    private val _isBookmarked = MutableStateFlow(false)
    val isBookmarked: StateFlow<Boolean> = _isBookmarked.asStateFlow()

    init {
        if (articleUrl.isNotBlank()) {
            viewModelScope.launch {
                _isBookmarked.value = useCases.isBookmarked(articleUrl)
                val bookmarked = useCases.getBookmark(articleUrl)
                if (bookmarked != null) {
                    _article.value = bookmarked.toUi(isBookmarked = true)
                }
            }
        }
    }

    fun setArticle(articleUi: ArticleUi?) {
        if (articleUi == null) {
            return
        }
        _article.value = articleUi
        _isBookmarked.value = articleUi.isBookmarked
    }

    fun toggleBookmark() {
        val current = _article.value ?: return
        viewModelScope.launch {
            _isBookmarked.value = useCases.toggleBookmark(current.toDomain())
            _article.value = current.copy(isBookmarked = _isBookmarked.value)
        }
    }

    companion object {
        const val ARG_URL = "url"
    }
}
