package com.cocktailassist.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cocktailassist.data.model.Cocktail
import com.cocktailassist.data.repository.CocktailRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DetailUiState(
    val cocktail: Cocktail? = null,
    val isLoading: Boolean = true
)

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: CocktailRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    fun loadCocktail(id: Int) {
        viewModelScope.launch {
            repository.getCocktailById(id).collect { cocktail ->
                _uiState.update { it.copy(cocktail = cocktail, isLoading = false) }
            }
        }
    }

    fun toggleFavorite() {
        val cocktail = _uiState.value.cocktail ?: return
        viewModelScope.launch {
            repository.toggleFavorite(cocktail)
        }
    }
}
