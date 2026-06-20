package com.example.cocktailconnoisseur.data.repository
import com.example.cocktailconnoisseur.data.local.AppDatabase
import com.example.cocktailconnoisseur.data.local.entity.FavoriteCocktailEntity
import com.example.cocktailconnoisseur.data.model.Cocktail
import com.example.cocktailconnoisseur.data.remote.CocktailApiService
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Die tatsächliche Umsetzung von Repository
 */
class CocktailRepositoryImpl @Inject constructor(
    private val apiService: CocktailApiService,
    private val database: AppDatabase
) : CocktailRepository {

    private val favoriteDao = database.favoriteCocktailDao()

    // Remote
    override suspend fun getRandomCocktail(): Result<Cocktail> = try {
        val response = apiService.getRandomCocktail()
        val cocktail = response.drinks?.firstOrNull()
            ?: throw Exception("No cocktail found")
        Result.success(cocktail)
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun searchCocktailByName(name: String): Result<List<Cocktail>> = try {
        val response = apiService.searchCocktailByName(name)
        Result.success(response.drinks ?: emptyList())
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun searchByIngredient(ingredient: String): Result<List<Cocktail>> = try {
        val response = apiService.searchByIngredient(ingredient)
        Result.success(response.drinks ?: emptyList())
    } catch (e: Exception) {
        Result.failure(e)
    }

    // Local Favorites
    override suspend fun addToFavorites(cocktail: Cocktail) {
        val entity = FavoriteCocktailEntity.fromCocktail(cocktail)
        favoriteDao.insertFavorite(entity)
    }

    override suspend fun removeFromFavorites(cocktail: Cocktail) {
        val entity = FavoriteCocktailEntity.fromCocktail(cocktail)
        favoriteDao.deleteFavorite(entity)
    }

    override fun getAllFavorites(): Flow<List<FavoriteCocktailEntity>> =
        favoriteDao.getAllFavorites()

    override suspend fun isFavorite(cocktailId: String): Boolean =
        favoriteDao.isFavorite(cocktailId)
}