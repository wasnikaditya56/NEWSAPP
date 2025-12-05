package com.aditya.a.wasnik.newsapp.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aditya.a.wasnik.newsapp.domain.model.Article
import com.aditya.a.wasnik.newsapp.domain.usecase.SearchNewsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn

class SearchViewModel(private val searchUC: SearchNewsUseCase) : ViewModel() {

    private val query = MutableStateFlow("")

    val result: StateFlow<List<Article>> =
        query.debounce(400)
            .filter { it.length >= 2 }
            .flatMapLatest { searchUC(it) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    fun updateQuery(q: String) {
        query.value = q
    }
}
