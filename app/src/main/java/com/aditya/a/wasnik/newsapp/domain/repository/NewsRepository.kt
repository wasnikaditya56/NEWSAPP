package com.aditya.a.wasnik.newsapp.domain.repository

import com.aditya.a.wasnik.newsapp.domain.model.Article
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    fun getHeadlines(): Flow<List<Article>>
    fun searchNews(query: String): Flow<List<Article>>
}
