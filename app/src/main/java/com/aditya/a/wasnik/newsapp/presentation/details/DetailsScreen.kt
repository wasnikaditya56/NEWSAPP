package com.aditya.a.wasnik.newsapp.presentation.details

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.aditya.a.wasnik.newsapp.domain.model.Article

@Composable
fun DetailsScreen(article: Article) {

    Column(Modifier.padding(16.dp)) {
        AsyncImage(model = article.image, contentDescription = null)
        Text(article.title, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(article.description)
        Spacer(Modifier.height(16.dp))

        Button(onClick = { /* open browser */ }) {
            Text("Read Full Article")
        }
    }
}
