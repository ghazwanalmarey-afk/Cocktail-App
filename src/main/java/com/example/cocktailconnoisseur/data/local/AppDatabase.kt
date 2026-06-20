package com.example.cocktailconnoisseur.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.cocktailconnoisseur.data.local.dao.FavoriteCocktailDao
import com.example.cocktailconnoisseur.data.local.entity.FavoriteCocktailEntity

/**
 * ـ Room Database App-Startseite
 */
@Database(
    entities = [FavoriteCocktailEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun favoriteCocktailDao(): FavoriteCocktailDao

    companion object {
        const val DATABASE_NAME = "cocktail_connoisseur_db"
    }
}