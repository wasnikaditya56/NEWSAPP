package com.aditya.a.wasnik.newsapp.presentation.search

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aditya.a.wasnik.newsapp.presentation.home.ArticleCard
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text


@Composable
fun SearchScreen(vm: SearchViewModel = viewModel()) {

    val results by vm.result.collectAsState()

    Column(Modifier.padding(16.dp)) {

        TextField(
            value = "",
            onValueChange = vm::updateQuery,
            label = { Text("Search news...") }
        )

        Spacer(Modifier.height(16.dp))

        LazyColumn {
            items(results) { ArticleCard(it) {} }
        }
    }
}
