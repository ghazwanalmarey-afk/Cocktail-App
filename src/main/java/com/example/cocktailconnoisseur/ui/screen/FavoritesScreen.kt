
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
import com.example.cocktailconnoisseur.ui.components.FavoriteCocktailCard
import com.example.cocktailconnoisseur.ui.viewmodel.FavoritesViewModel

@Composable
fun FavoritesScreen(
    navController: NavHostController? = null,
    viewModel: FavoritesViewModel = hiltViewModel()
) {
    val favorites by viewModel.favorites.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Favorite  (${favorites.size}",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (favorites.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Es gibt noch keine Lieblingsccocktails \nzum Startbildschirm hinzufügen",
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn {
                items(favorites) { entity ->
                    FavoriteCocktailCard(
                        entity = entity,
                        onFavoriteClick = {
                        },
                        onClick = {
                            navController?.navigate("detail/${entity.id}")
                        }
                    )
                }
            }
        }
    }
}