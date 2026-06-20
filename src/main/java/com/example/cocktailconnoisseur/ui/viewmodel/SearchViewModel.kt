package com.example.cocktailconnoisseur.ui.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cocktailconnoisseur.data.model.Cocktail
import com.example.cocktailconnoisseur.data.repository.CocktailRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: CocktailRepository
) : ViewModel() {

    private val _searchResults = MutableStateFlow<List<Cocktail>>(emptyList())
    val searchResults: StateFlow<List<Cocktail>> = _searchResults.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun searchByName(name: String) {
        if (name.isBlank()) {
            _searchResults.value = emptyList()
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            val result = repository.searchCocktailByName(name)
            result.onSuccess { cocktails ->
                _searchResults.value = cocktails
            }.onFailure { error ->
                _errorMessage.value = error.message
                _searchResults.value = emptyList()
            }

            _isLoading.value = false
        }
    }

    fun searchByIngredient(ingredient: String) {
        if (ingredient.isBlank()) return

        viewModelScope.launch {
            _isLoading.value = true
            val result = repository.searchByIngredient(ingredient)
            result.onSuccess { cocktails ->
                _searchResults.value = cocktails
            }.onFailure {
                _searchResults.value = emptyList()
            }
            _isLoading.value = false
        }
    }
}