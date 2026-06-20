package com.example.cocktailconnoisseur.data.local.entity


import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity Um Ihre Lieblingscocktails aufzubewahren in Room Database
 * Wir verwenden idDrink als Primärschlüssel, um Duplikate zu vermeiden.
 */
@Entity(tableName = "favorite_cocktails")
data class FavoriteCocktailEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val imageUrl: String?,
    val instructions: String?,
    val category: String?,
    val alcoholic: String?,
    val glass: String?,

    val ingredients: String,
    val measures: String
) {
    companion object {
        /**
        Cocktail (von der API) in FavoriteCocktailEntity konvertieren
         */
        fun fromCocktail(cocktail: com.example.cocktailconnoisseur.data.model.Cocktail): FavoriteCocktailEntity {
            val ingList = cocktail.getIngredientsWithMeasures()
            val ingredientsStr = ingList.joinToString(",") { it.first }
            val measuresStr = ingList.joinToString(",") { it.second }

            return FavoriteCocktailEntity(
                id = cocktail.id,
                name = cocktail.name,
                imageUrl = cocktail.imageUrl,
                instructions = cocktail.instructions,
                category = cocktail.category,
                alcoholic = cocktail.alcoholic,
                glass = cocktail.glass,
                ingredients = ingredientsStr,
                measures = measuresStr
            )
        }
    }
}