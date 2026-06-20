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
class HomeViewModel @Inject constructor(
    private val repository: CocktailRepository
) : ViewModel() {

    private val _randomCocktail = MutableStateFlow<Result<Cocktail>?>(null)
    val randomCocktail: StateFlow<Result<Cocktail>?> = _randomCocktail.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadRandomCocktail()
    }

    fun loadRandomCocktail() {
        viewModelScope.launch {
            _isLoading.value = true
            val result = repository.getRandomCocktail()
            _randomCocktail.value = result
            _isLoading.value = false
        }
    }
}