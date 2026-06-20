package com.example.cocktailconnoisseur.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cocktailconnoisseur.data.local.entity.FavoriteCocktailEntity
import com.example.cocktailconnoisseur.data.model.Cocktail
import com.example.cocktailconnoisseur.data.repository.CocktailRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val repository: CocktailRepository
) : ViewModel() {

    val favorites: StateFlow<List<FavoriteCocktailEntity>> = repository.getAllFavorites()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun toggleFavorite(cocktail: Cocktail) {
        viewModelScope.launch {
            if (repository.isFavorite(cocktail.id)) {
                repository.removeFromFavorites(cocktail)
            } else {
                repository.addToFavorites(cocktail)
            }
        }
    }
}