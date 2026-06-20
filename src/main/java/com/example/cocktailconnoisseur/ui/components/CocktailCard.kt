package com.example.cocktailconnoisseur.ui.components


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.cocktailconnoisseur.data.local.entity.FavoriteCocktailEntity
import com.example.cocktailconnoisseur.data.model.Cocktail

@Composable
fun CocktailCard(
    cocktail: Cocktail,
    onFavoriteClick: () -> Unit = {},
    onClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column {
            AsyncImage(
                model = cocktail.imageUrl,
                contentDescription = cocktail.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop
            )

            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = cocktail.name,
                        style = MaterialTheme.typography.titleLarge
                    )

                    IconButton(onClick = onFavoriteClick) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = "Favorite",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                if (cocktail.category != null) {
                    Text(
                        text = cocktail.category,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Composable
fun FavoriteCocktailCard(
    entity: FavoriteCocktailEntity,
    onFavoriteClick: () -> Unit = {},
    onClick: () -> Unit = {}
) {
    val cocktail = Cocktail(
        id = entity.id,
        name = entity.name,
        imageUrl = entity.imageUrl,
        instructions = entity.instructions,
        category = entity.category,
        alcoholic = entity.alcoholic,
        glass = entity.glass,
        ingredient1 = null, ingredient2 = null, ingredient3 = null, ingredient4 = null, ingredient5 = null,
        ingredient6 = null, ingredient7 = null, ingredient8 = null, ingredient9 = null, ingredient10 = null,
        ingredient11 = null, ingredient12 = null, ingredient13 = null, ingredient14 = null, ingredient15 = null,
        measure1 = null, measure2 = null, measure3 = null, measure4 = null, measure5 = null,
        measure6 = null, measure7 = null, measure8 = null, measure9 = null, measure10 = null,
        measure11 = null, measure12 = null, measure13 = null, measure14 = null, measure15 = null
    )

    CocktailCard(
        cocktail = cocktail,
        onFavoriteClick = onFavoriteClick,
        onClick = onClick
    )
}