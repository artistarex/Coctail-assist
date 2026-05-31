package com.cocktailassist.ui.ingredients

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cocktailassist.data.model.Cocktail
import com.cocktailassist.data.model.Season
import com.cocktailassist.data.repository.CocktailRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class IngredientsUiState(
    val selectedIngredients: List<String> = emptyList(),
    val matchingCocktails: List<Cocktail> = emptyList(),
    val currentInput: String = "",
    val isSearching: Boolean = false,
    val currentSeason: Season = Season.current()
)

@HiltViewModel
class IngredientsViewModel @Inject constructor(
    private val repository: CocktailRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(IngredientsUiState())
    val uiState: StateFlow<IngredientsUiState> = _uiState.asStateFlow()

    fun onInputChange(value: String) {
        _uiState.update { it.copy(currentInput = value) }
    }

    fun addIngredient(ingredient: String) {
        val trimmed = ingredient.trim()
        if (trimmed.isBlank()) return
        if (_uiState.value.selectedIngredients.any { it.equals(trimmed, ignoreCase = true) }) return

        val newList = _uiState.value.selectedIngredients + trimmed
        _uiState.update { it.copy(selectedIngredients = newList, currentInput = "") }
        searchByIngredients(newList)
    }

    fun removeIngredient(ingredient: String) {
        val newList = _uiState.value.selectedIngredients.filter { it != ingredient }
        _uiState.update { it.copy(selectedIngredients = newList) }
        if (newList.isEmpty()) {
            _uiState.update { it.copy(matchingCocktails = emptyList(), isSearching = false) }
        } else {
            searchByIngredients(newList)
        }
    }

    fun clearAll() {
        _uiState.update {
            IngredientsUiState(currentSeason = it.currentSeason)
        }
    }

    private fun searchByIngredients(ingredients: List<String>) {
        _uiState.update { it.copy(isSearching = true) }
        viewModelScope.launch {
            repository.getCocktailsByIngredients(ingredients)
                .collect { cocktails ->
                    val season = _uiState.value.currentSeason.name
                    val sorted = cocktails.sortedWith(
                        compareByDescending<Cocktail> { c ->
                            ingredients.count { ing ->
                                c.ingredients.contains(ing, ignoreCase = true)
                            }
                        }.thenBy { c -> if (c.season == season || c.season == "All") 0 else 1 }
                    )
                    _uiState.update { it.copy(matchingCocktails = sorted, isSearching = false) }
                }
        }
    }

    fun toggleFavorite(cocktail: Cocktail) {
        viewModelScope.launch {
            repository.toggleFavorite(cocktail)
        }
    }

    fun addQuickIngredient(ingredient: String) = addIngredient(ingredient)
}
