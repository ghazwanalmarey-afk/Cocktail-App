package com.example.cocktailconnoisseur.data.local.dao


import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.cocktailconnoisseur.data.local.entity.FavoriteCocktailEntity
import kotlinx.coroutines.flow.Flow

/**
 * Datenzugriffsobjekt zur Verwaltung der Favoritentabelle */
@Dao
interface FavoriteCocktailDao {

    /**
     * Cocktail zu den Favoriten hinzufügen (vorhandenen ersetzen)
     * */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(cocktail: FavoriteCocktailEntity)

    /**
    Cocktail aus den Favoriten löschen     */
    @Delete
    suspend fun deleteFavorite(cocktail: FavoriteCocktailEntity)

    /**
     * Alle Favoriten als Ablauf abrufen (mit automatischer Sprachausgabe bei Änderungen)
     * */
    @Query("SELECT * FROM favorite_cocktails ORDER BY name ASC")
    fun getAllFavorites(): Flow<List<FavoriteCocktailEntity>>

    /**
     * Prüfen Sie, ob der Cocktail tatsächlich ein Favorit ist.
     * */
    @Query("SELECT EXISTS(SELECT 1 FROM favorite_cocktails WHERE id = :cocktailId)")
    suspend fun isFavorite(cocktailId: String): Boolean
}