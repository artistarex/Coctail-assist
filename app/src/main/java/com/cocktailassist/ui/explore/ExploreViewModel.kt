package com.cocktailassist.ui.explore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cocktailassist.data.model.Cocktail
import com.cocktailassist.data.repository.CocktailRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ExploreUiState(
    val cocktails: List<Cocktail> = emptyList(),
    val searchQuery: String = "",
    val selectedCategory: String = "ALL",
    val selectedSeason: String = "ALL",
    val selectedSpirit: String = "",
    val isLoading: Boolean = true,
    val allSpirits: List<String> = emptyList()
)

private data class FilterState(
    val query: String = "",
    val category: String = "ALL",
    val season: String = "ALL",
    val spirit: String = ""
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class ExploreViewModel @Inject constructor(
    private val repository: CocktailRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExploreUiState())
    val uiState: StateFlow<ExploreUiState> = _uiState.asStateFlow()

    private val filterState = MutableStateFlow(FilterState())

    init {
        viewModelScope.launch {
            repository.getAllBaseSpirits().collect { spirits ->
                _uiState.update { it.copy(allSpirits = spirits) }
            }
        }

        viewModelScope.launch {
            filterState
                .flatMapLatest { filter ->
                    when {
                        filter.query.isNotBlank() -> repository.searchCocktails(filter.query)
                        filter.category != "ALL" -> repository.getCocktailsByCategory(filter.category)
                        filter.season != "ALL" -> repository.getCocktailsBySeason(filter.season)
                        filter.spirit.isNotBlank() -> repository.filterCocktails(baseSpirit = filter.spirit)
                        else -> repository.getAllCocktails()
                    }
                }
                .collect { cocktails ->
                    _uiState.update { it.copy(cocktails = cocktails, isLoading = false) }
                }
        }
    }

    fun onSearchQueryChange(query: String) {
        filterState.update { it.copy(query = query) }
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun onCategorySelect(category: String) {
        filterState.update { it.copy(category = category, season = "ALL", query = "") }
        _uiState.update { it.copy(selectedCategory = category, selectedSeason = "ALL", searchQuery = "") }
    }

    fun onSeasonSelect(season: String) {
        val newSeason = if (filterState.value.season == season) "ALL" else season
        filterState.update { it.copy(season = newSeason, category = "ALL") }
        _uiState.update { it.copy(selectedSeason = newSeason, selectedCategory = "ALL") }
    }

    fun onSpiritSelect(spirit: String) {
        filterState.update { it.copy(spirit = spirit) }
        _uiState.update { it.copy(selectedSpirit = spirit) }
    }

    fun clearFilters() {
        filterState.value = FilterState()
        _uiState.update { ExploreUiState(allSpirits = it.allSpirits, isLoading = false) }
    }

    fun toggleFavorite(cocktail: Cocktail) {
        viewModelScope.launch {
            repository.toggleFavorite(cocktail)
        }
    }
}
