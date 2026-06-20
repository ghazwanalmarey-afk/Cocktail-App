package com.example.cocktailconnoisseur.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.cocktailconnoisseur.ui.components.CocktailCard
import com.example.cocktailconnoisseur.ui.viewmodel.FavoritesViewModel
import com.example.cocktailconnoisseur.ui.viewmodel.SearchViewModel

@Composable
fun SearchScreen(
    navController: NavHostController? = null,
    searchViewModel: SearchViewModel = hiltViewModel(),
    favoritesViewModel: FavoritesViewModel = hiltViewModel()
) {
    var searchText by remember { mutableStateOf("") }
    val searchResults by searchViewModel.searchResults.collectAsState()
    val isLoading by searchViewModel.isLoading.collectAsState()
    val error by searchViewModel.errorMessage.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = searchText,
            onValueChange = {
                searchText = it
                searchViewModel.searchByName(it)
            },
            label = { Text("Suche nach einem Cocktail anhand seines Namens...") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (error != null) {
            Text("error : $error", color = MaterialTheme.colorScheme.error)
        } else if (searchResults.isNotEmpty()) {
            LazyColumn {
                items(searchResults) { cocktail ->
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
            }
        } else if (searchText.isNotBlank()) {
            Text(
                text = "Keine Ergebnisse gefunden",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
    }
}