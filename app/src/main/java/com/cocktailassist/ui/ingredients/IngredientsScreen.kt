package com.cocktailassist.ui.ingredients

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.cocktailassist.ui.components.CocktailListItem

private val quickIngredients = listOf(
    "Votka", "Cin", "Beyaz Rom", "Koyu Rom", "Tequila", "Bourbon Viski",
    "Scotch Viski", "Konyak", "Campari", "Aperol", "Kahlúa",
    "Cointreau", "Grenadine", "Limon Suyu", "Lime Suyu", "Portakal Suyu",
    "Ananas Suyu", "Hindistancevizi Kreması", "Soda Suyu", "Zencefilli Bira",
    "Bal", "Şeker Şurubu", "Nane", "Tarçın", "Yumurta Akı"
)

@Composable
fun IngredientsScreen(
    onCocktailClick: (Int) -> Unit,
    viewModel: IngredientsViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Malzemelere Göre",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp),
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = "Elindeki malzemeleri seç, yapabileceğin tarifleri keşfet",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = state.currentInput,
                onValueChange = viewModel::onInputChange,
                placeholder = { Text("Malzeme ekle...") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp),
                singleLine = true
            )
            FilledIconButton(
                onClick = { viewModel.addIngredient(state.currentInput) },
                enabled = state.currentInput.isNotBlank()
            ) {
                Icon(Icons.Default.Add, contentDescription = "Ekle")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (state.selectedIngredients.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                state.selectedIngredients.forEach { ingredient ->
                    InputChip(
                        selected = true,
                        onClick = { viewModel.removeIngredient(ingredient) },
                        label = { Text(ingredient) },
                        trailingIcon = {
                            Icon(
                                Icons.Default.Close,
                                contentDescription = "Kaldır",
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    )
                }
                if (state.selectedIngredients.isNotEmpty()) {
                    TextButton(onClick = viewModel::clearAll) {
                        Text("Temizle", color = MaterialTheme.colorScheme.error)
                    }
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
        }

        Text(
            text = "Hızlı Seçim:",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )

        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            quickIngredients
                .filter { it !in state.selectedIngredients }
                .take(15)
                .forEach { ingredient ->
                    SuggestionChip(
                        onClick = { viewModel.addQuickIngredient(ingredient) },
                        label = { Text(ingredient, style = MaterialTheme.typography.labelSmall) }
                    )
                }
        }

        Spacer(modifier = Modifier.height(12.dp))

        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))

        if (state.isSearching) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (state.selectedIngredients.isEmpty()) {
            EmptyIngredientsPlaceholder(season = state.currentSeason.emoji)
        } else if (state.matchingCocktails.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("😔", style = MaterialTheme.typography.displayLarge)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Bu malzemelerle yapabileceğin bir tarif bulunamadı",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            Text(
                text = "🎉 ${state.matchingCocktails.size} tarif yapabilirsin!",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            LazyColumn(
                contentPadding = PaddingValues(bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                items(state.matchingCocktails, key = { it.id }) { cocktail ->
                    CocktailListItem(
                        cocktail = cocktail,
                        onClick = { onCocktailClick(cocktail.id) },
                        onFavoriteClick = { viewModel.toggleFavorite(cocktail) }
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyIngredientsPlaceholder(season: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(season, style = MaterialTheme.typography.displayLarge)
            Text(
                "Elindeki malzemeleri ekle",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                "Hangi kokteyülleri yapabileceğini hemen görelim!",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
