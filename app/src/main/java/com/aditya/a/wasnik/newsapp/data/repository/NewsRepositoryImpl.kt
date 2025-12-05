package com.aditya.a.wasnik.newsapp.data.repository

import com.aditya.a.wasnik.newsapp.data.remote.NewsApi
import com.aditya.a.wasnik.newsapp.domain.model.Article
import com.aditya.a.wasnik.newsapp.domain.model.toArticle
import com.aditya.a.wasnik.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class NewsRepositoryImpl(private val api: NewsApi, private val apiKey: String) : NewsRepository {

    override fun getHeadlines(): Flow<List<Article>> = flow {
        val response = api.getHeadlines(apiKey = apiKey)
        emit(response.articles.map { it.toArticle() })
    }

    override fun searchNews(query: String): Flow<List<Article>> = flow {
        val response = api.searchNews(query, apiKey = apiKey)
        emit(response.articles.map { it.toArticle() })
    }
}
