package com.aditya.a.wasnik.newsapp.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aditya.a.wasnik.newsapp.domain.model.Article
import com.aditya.a.wasnik.newsapp.domain.usecase.GetHeadlinesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

class HomeViewModel(
    private val headlinesUC: GetHeadlinesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState())
    val state = _state.asStateFlow()

    init {
        loadHeadlines()
    }

    private fun loadHeadlines() = viewModelScope.launch {
        headlinesUC()
            .onStart { _state.value = HomeUiState(loading = true) }
            .catch { _state.value = HomeUiState(error = it.message) }
            .collect { list -> _state.value = HomeUiState(articles = list) }
    }
}

data class HomeUiState(
    val loading: Boolean = false,
    val articles: List<Article> = emptyList(),
    val error: String? = null
)
