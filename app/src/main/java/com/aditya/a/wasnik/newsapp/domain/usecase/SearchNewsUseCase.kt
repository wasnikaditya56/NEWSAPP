package com.aditya.a.wasnik.newsapp.domain.usecase

import com.aditya.a.wasnik.newsapp.domain.repository.NewsRepository

class SearchNewsUseCase(private val repo: NewsRepository) {
    operator fun invoke(query: String) = repo.searchNews(query)
}