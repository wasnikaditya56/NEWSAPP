package com.aditya.a.wasnik.newsapp.presentation.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Search : Screen("search")
    object Details : Screen("details")
}