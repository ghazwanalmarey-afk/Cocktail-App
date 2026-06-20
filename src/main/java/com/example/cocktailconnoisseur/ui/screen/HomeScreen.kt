package com.example.cocktailconnoisseur.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.cocktailconnoisseur.data.model.Cocktail
import com.example.cocktailconnoisseur.ui.components.CocktailCard
import com.example.cocktailconnoisseur.ui.viewmodel.FavoritesViewModel
import com.example.cocktailconnoisseur.ui.viewmodel.HomeViewModel


@Composable
fun HomeScreen(
    navController: NavHostController? = null,
    homeViewModel: HomeViewModel = hiltViewModel(),
    favoritesViewModel: FavoritesViewModel = hiltViewModel()
) {
    val randomCocktail by homeViewModel.randomCocktail.collectAsState()
    val isLoading by homeViewModel.isLoading.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Cocktail Connoisseur",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        when {
            isLoading -> {
                CircularProgressIndicator()
                Text("Zufälliger Cocktail wird geladen...", modifier = Modifier.padding(top = 16.dp))
            }

            randomCocktail?.isSuccess == true -> {
                val cocktail = randomCocktail!!.getOrNull()!!

                CocktailCard(
                    cocktail = cocktail,
                    onFavoriteClick = {
                        favoritesViewModel.toggleFavorite(cocktail)
                    },
                    onClick = {
                        navController?.navigate("detail/${cocktail.id}")
                    }
                )
            }

            else -> {
                Text(
                    text = "Beim Laden des Cocktails ist ein Fehler aufgetreten.",
                    color = MaterialTheme.colorScheme.error
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { homeViewModel.loadRandomCocktail() }) {
                    Text("Versuchen Sie es erneut")
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { homeViewModel.loadRandomCocktail() },
            enabled = !isLoading,
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text("Ein weiterer zufälliger Cocktail 🍹")
        }
    }
}