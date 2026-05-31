package com.cocktailassist.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.cocktailassist.ui.detail.DetailScreen
import com.cocktailassist.ui.explore.ExploreScreen
import com.cocktailassist.ui.home.HomeScreen
import com.cocktailassist.ui.ingredients.IngredientsScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Home.route
) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Home.route) {
            HomeScreen(
                onCocktailClick = { id ->
                    navController.navigate(Screen.Detail.createRoute(id))
                },
                onSeeAllSeason = {
                    navController.navigate(Screen.Explore.route)
                }
            )
        }
        composable(Screen.Explore.route) {
            ExploreScreen(
                onCocktailClick = { id ->
                    navController.navigate(Screen.Detail.createRoute(id))
                }
            )
        }
        composable(Screen.Ingredients.route) {
            IngredientsScreen(
                onCocktailClick = { id ->
                    navController.navigate(Screen.Detail.createRoute(id))
                }
            )
        }
        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("cocktailId") { type = NavType.IntType })
        ) { backStack ->
            val id = backStack.arguments?.getInt("cocktailId") ?: return@composable
            DetailScreen(
                cocktailId = id,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
