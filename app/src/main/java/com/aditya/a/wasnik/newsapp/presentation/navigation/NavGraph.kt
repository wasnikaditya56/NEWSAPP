package com.aditya.a.wasnik.newsapp.presentation.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.aditya.a.wasnik.newsapp.domain.model.Article
import com.aditya.a.wasnik.newsapp.presentation.details.DetailsScreen
import com.aditya.a.wasnik.newsapp.presentation.home.HomeScreen
import com.aditya.a.wasnik.newsapp.presentation.search.SearchScreen
import com.google.gson.Gson

@Composable
fun AppNavGraph() {

    val nav = rememberNavController()

    NavHost(nav, startDestination = Screen.Home.route) {

        composable(Screen.Home.route) {
            HomeScreen { article ->
                nav.navigate("details/${Uri.encode(Gson().toJson(article))}")
            }
        }

        composable(Screen.Search.route) { SearchScreen() }

        composable(
            "details/{article}",
            arguments = listOf(navArgument("article") { type = NavType.StringType })
        ) {
            val json = it.arguments!!.getString("article")!!
            DetailsScreen(Gson().fromJson(json, Article::class.java))
        }
    }
}
