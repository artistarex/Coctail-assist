package com.cocktailassist.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cocktailassist.data.model.Cocktail
import com.cocktailassist.data.model.Season
import com.cocktailassist.data.repository.CocktailRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val currentSeason: Season = Season.current(),
    val seasonalCocktails: List<Cocktail> = emptyList(),
    val popularCocktails: List<Cocktail> = emptyList(),
    val favorites: List<Cocktail> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: CocktailRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        val season = Season.current()
        viewModelScope.launch {
            combine(
                repository.getCocktailsBySeason(season.name),
                repository.getAllCocktails(),
                repository.getFavorites()
            ) { seasonal, all, favs ->
                HomeUiState(
                    currentSeason = season,
                    seasonalCocktails = seasonal.take(6),
                    popularCocktails = all.shuffled().take(8),
                    favorites = favs.take(6),
                    isLoading = false
                )
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    fun toggleFavorite(cocktail: Cocktail) {
        viewModelScope.launch {
            repository.toggleFavorite(cocktail)
        }
    }
}
