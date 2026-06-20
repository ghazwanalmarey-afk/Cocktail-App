package com.example.cocktailconnoisseur.ui.navigation

sealed class Screen(val route: String, val title: String) {
    data object Home : Screen("home", "Home")
    data object Search : Screen("search", "Search")
    data object Favorites : Screen("favorites", "Favorites")
}