package com.aditya.a.wasnik.newsapp.domain.model

import com.aditya.a.wasnik.newsapp.data.remote.ArticleDto

data class Article(
    val title: String,
    val description: String,
    val image: String,
    val url: String
)

fun ArticleDto.toArticle() = Article(
    title = title ?: "",
    description = description ?: "",
    image = urlToImage ?: "",
    url = url ?: ""
)