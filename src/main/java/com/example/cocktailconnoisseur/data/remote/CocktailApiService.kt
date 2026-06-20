package com.example.cocktailconnoisseur.data.remote
import com.example.cocktailconnoisseur.data.model.CocktailResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit Service لـ CocktailDB API
 */
interface CocktailApiService {

    /**
     * Bringt einen zufällig ausgewählten Cocktail
     */
    @GET("random.php")
    suspend fun getRandomCocktail(): CocktailResponse

    /**
     * Suche nach einem Cocktail anhand des Namens
     * * zum beispiel: ?s=Margarita
     */
    @GET("search.php")
    suspend fun searchCocktailByName(@Query("s") name: String): CocktailResponse

    /**
     * Suche nach Cocktails mit einer bestimmten Zutat

     * Beispiel: ?i=Gin
     */
    @GET("filter.php")
    suspend fun searchByIngredient(@Query("i") ingredient: String): CocktailResponse
}