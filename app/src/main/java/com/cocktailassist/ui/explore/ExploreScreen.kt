package com.cocktailassist.ui.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.cocktailassist.data.model.Season
import com.cocktailassist.ui.components.CocktailListItem
import com.cocktailassist.ui.components.categoryColor
import com.cocktailassist.ui.components.seasonColor

private val categories = listOf(
    "ALL" to "Tümü 🍹",
    "Cocktail" to "Kokteyl 🍸",
    "Classic" to "Klasik 🎩",
    "Tropical" to "Tropikal 🌴",
    "Sour" to "Ekşi 🍋",
    "Sparkling" to "Köpüklü 🥂",
    "Shot" to "Shot 🥃",
    "Mocktail" to "Alkolsüz 🧃",
    "Hot" to "Sıcak ☕"
)

@Composable
fun ExploreScreen(
    onCocktailClick: (Int) -> Unit,
    viewModel: ExploreViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Keşfet",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp),
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = state.searchQuery,
            onValueChange = viewModel::onSearchQueryChange,
            placeholder = { Text("Kokteyl, malzeme veya kategori ara...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {
                if (state.searchQuery.isNotBlank()) {
                    IconButton(onClick = { viewModel.onSearchQueryChange("") }) {
                        Icon(Icons.Default.Clear, contentDescription = null)
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Season.entries.forEach { season ->
                val isSelected = state.selectedSeason == season.name
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        viewModel.onSeasonSelect(if (isSelected) "ALL" else season.name)
                    },
                    label = { Text("${season.emoji} ${season.displayName}") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = seasonColor(season.name).copy(alpha = 0.3f),
                        selectedLabelColor = seasonColor(season.name)
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { (key, label) ->
                val isSelected = state.selectedCategory == key
                FilterChip(
                    selected = isSelected,
                    onClick = { viewModel.onCategorySelect(key) },
                    label = { Text(label) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = if (key == "ALL")
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                        else categoryColor(key).copy(alpha = 0.2f),
                        selectedLabelColor = if (key == "ALL")
                            MaterialTheme.colorScheme.primary
                        else categoryColor(key)
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (state.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Text(
                text = "${state.cocktails.size} kokteyl bulundu",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )

            LazyColumn(
                contentPadding = PaddingValues(bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                if (state.cocktails.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("🔍", style = MaterialTheme.typography.displayLarge)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    "Kokteyl bulunamadı",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                TextButton(onClick = viewModel::clearFilters) {
                                    Text("Filtreleri Temizle")
                                }
                            }
                        }
                    }
                } else {
                    items(state.cocktails, key = { it.id }) { cocktail ->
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
}
