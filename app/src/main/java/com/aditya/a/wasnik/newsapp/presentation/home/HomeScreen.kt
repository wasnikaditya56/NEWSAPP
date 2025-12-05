package com.aditya.a.wasnik.newsapp.presentation.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.aditya.a.wasnik.newsapp.domain.model.Article

@Composable
fun HomeScreen(
    vm: HomeViewModel = viewModel(),
    navigateToDetails: (Article) -> Unit
) {
    val state by vm.state.collectAsState()

    when {
        state.loading -> CircularProgressIndicator()
        state.error != null -> Text("Error: ${state.error}")

        else -> LazyColumn {
            items(state.articles) { article ->
                ArticleCard(article) {
                    navigateToDetails(article)
                }
            }
        }
    }
}

@Composable
fun ArticleCard(article: Article, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column {
            AsyncImage(model = article.image, contentDescription = null)
            Text(article.title, fontSize = 20.sp, modifier = Modifier.padding(8.dp))
            Text(article.description, maxLines = 2, modifier = Modifier.padding(8.dp))
        }
    }
}

