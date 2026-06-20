package com.example.cocktailconnoisseur.ui.screen


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.cocktailconnoisseur.data.model.Cocktail
import com.example.cocktailconnoisseur.ui.viewmodel.FavoritesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CocktailDetailScreen(
    cocktail: Cocktail,
    navController: NavHostController,
    favoritesViewModel: FavoritesViewModel = hiltViewModel()
) {
    val favorites by favoritesViewModel.favorites.collectAsState()
    val isFavorite = favorites.any { it.id == cocktail.id }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(cocktail.name) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { favoritesViewModel.toggleFavorite(cocktail) }) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (isFavorite) MaterialTheme.colorScheme.primary else LocalContentColor.current
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            AsyncImage(
                model = cocktail.imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),
                contentScale = ContentScale.Crop
            )

            Column(modifier = Modifier.padding(16.dp)) {
                if (cocktail.category != null) {
                    Text("Einstufung: ${cocktail.category}", style = MaterialTheme.typography.bodyLarge)
                }
                if (cocktail.alcoholic != null) {
                    Text("Typ: ${cocktail.alcoholic}", style = MaterialTheme.typography.bodyLarge)
                }
                if (cocktail.glass != null) {
                    Text("Glass: ${cocktail.glass}", style = MaterialTheme.typography.bodyLarge)
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(" zubereitung:", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = cocktail.instructions ?: "Es Gibt keine verfügbare Methode",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text("Die Komponanten:", style = MaterialTheme.typography.titleMedium)
                cocktail.getIngredientsWithMeasures().forEach { (ing, measure) ->
                    Text(
                        text = "• $ing ${if (measure.isNotBlank()) "($measure)" else ""}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}