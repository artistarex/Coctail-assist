package com.cocktailassist.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Explore : Screen("explore")
    object Ingredients : Screen("ingredients")
    object Favorites : Screen("favorites")
    object Detail : Screen("detail/{cocktailId}") {
        fun createRoute(id: Int) = "detail/$id"
    }
}
