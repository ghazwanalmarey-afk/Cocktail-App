package com.example.cocktailconnoisseur.data.repository

import com.example.cocktailconnoisseur.data.model.Cocktail
import com.example.cocktailconnoisseur.data.local.entity.FavoriteCocktailEntity
import kotlinx.coroutines.flow.Flow

/**
 * Repository Pattern - Hauptdatenschnittstelle
 * Es kombiniert Remote (API) و Local (Room)
 */
interface CocktailRepository {

    // Remote operations
    suspend fun getRandomCocktail(): Result<Cocktail>
    suspend fun searchCocktailByName(name: String): Result<List<Cocktail>>
    suspend fun searchByIngredient(ingredient: String): Result<List<Cocktail>>

    // Local operations (Favorites)
    suspend fun addToFavorites(cocktail: Cocktail)
    suspend fun removeFromFavorites(cocktail: Cocktail)
    fun getAllFavorites(): Flow<List<FavoriteCocktailEntity>>
    suspend fun isFavorite(cocktailId: String): Boolean
}