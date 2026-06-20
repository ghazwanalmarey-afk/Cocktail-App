
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.cocktailconnoisseur.ui.screen.MainScreen
import com.example.cocktailconnoisseur.ui.theme.CocktailConnoisseurTheme
import dagger.hilt.android.AndroidEntryPoint


/**
 * Main Activity app Cocktail Connoisseur
 *  use  Jetpack Compose + Hilt + MVVM + Room
 */

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CocktailConnoisseurTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen()
                }
            }
        }
    }
}