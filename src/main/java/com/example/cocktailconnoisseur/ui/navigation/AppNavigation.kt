package com.example.cocktailconnoisseur.ui.navigation


import FavoritesScreen
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.cocktailconnoisseur.ui.screen.CocktailDetailScreen
import com.example.cocktailconnoisseur.ui.screen.HomeScreen
import com.example.cocktailconnoisseur.ui.screen.SearchScreen

@Composable
fun AppNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        composable(Screen.Search.route) {
            SearchScreen(navController = navController)
        }
        composable(Screen.Favorites.route) {
            FavoritesScreen(navController = navController)
        }

        composable("detail/{cocktailId}") { backStackEntry ->
            val cocktailId = backStackEntry.arguments?.getString("cocktailId") ?: return@composable

            CocktailDetailScreen(
                cocktail = com.example.cocktailconnoisseur.data.model.Cocktail(
                    id = cocktailId,
                    name = "Cocktail Detail",
                    imageUrl = null,
                    instructions = "Die Details zu den Cocktails werden hier hochgeladen.",
                    category = null,
                    alcoholic = null,
                    glass = null,
                    ingredient1 = null, ingredient2 = null, ingredient3 = null, ingredient4 = null, ingredient5 = null,
                    ingredient6 = null, ingredient7 = null, ingredient8 = null, ingredient9 = null, ingredient10 = null,
                    ingredient11 = null, ingredient12 = null, ingredient13 = null, ingredient14 = null, ingredient15 = null,
                    measure1 = null, measure2 = null, measure3 = null, measure4 = null, measure5 = null,
                    measure6 = null, measure7 = null, measure8 = null, measure9 = null, measure10 = null,
                    measure11 = null, measure12 = null, measure13 = null, measure14 = null, measure15 = null
                ),
                navController = navController
            )
        }
    }
}