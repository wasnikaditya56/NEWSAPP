package com.aditya.a.wasnik.newsapp.data.remote

data class ArticleDto(
    val title: String?,
    val description: String?,
    val urlToImage: String?,
    val url: String?
)

data class NewsResponseDto(val articles: List<ArticleDto>)