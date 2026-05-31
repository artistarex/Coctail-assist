package com.cocktailassist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.cocktailassist.ui.navigation.NavGraph
import com.cocktailassist.ui.navigation.Screen
import com.cocktailassist.ui.theme.CocktailAssistTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CocktailAssistTheme {
                CocktailApp()
            }
        }
    }
}

@Composable
fun CocktailApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val topRoutes = setOf(Screen.Home.route, Screen.Explore.route, Screen.Ingredients.route)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (currentRoute in topRoutes) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentRoute == Screen.Home.route,
                        onClick = {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Home.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                if (currentRoute == Screen.Home.route) Icons.Filled.Home else Icons.Outlined.Home,
                                contentDescription = null
                            )
                        },
                        label = { Text("Ana Sayfa") }
                    )
                    NavigationBarItem(
                        selected = currentRoute == Screen.Explore.route,
                        onClick = {
                            navController.navigate(Screen.Explore.route) {
                                popUpTo(Screen.Home.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                if (currentRoute == Screen.Explore.route) Icons.Filled.Search else Icons.Outlined.Search,
                                contentDescription = null
                            )
                        },
                        label = { Text("Keşfet") }
                    )
                    NavigationBarItem(
                        selected = currentRoute == Screen.Ingredients.route,
                        onClick = {
                            navController.navigate(Screen.Ingredients.route) {
                                popUpTo(Screen.Home.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Text("🧪") },
                        label = { Text("Malzeme") }
                    )
                }
            }
        }
    ) { _ ->
        NavGraph(
            navController = navController,
            startDestination = Screen.Home.route
        )
    }
}
