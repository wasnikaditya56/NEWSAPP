package com.aditya.a.wasnik.newsapp.domain.usecase

import com.aditya.a.wasnik.newsapp.domain.repository.NewsRepository

class GetHeadlinesUseCase(private val repo: NewsRepository) {
    operator fun invoke() = repo.getHeadlines()
}