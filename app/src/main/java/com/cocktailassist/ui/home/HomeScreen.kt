package com.cocktailassist.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.cocktailassist.ui.components.CocktailCard
import com.cocktailassist.ui.components.CocktailListItem
import com.cocktailassist.ui.components.seasonColor

@Composable
fun HomeScreen(
    onCocktailClick: (Int) -> Unit,
    onSeeAllSeason: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    if (state.isLoading) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        }
        return
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 100.dp)
    ) {
        item {
            SeasonBanner(state = state, onSeeAll = onSeeAllSeason)
        }

        if (state.seasonalCocktails.isNotEmpty()) {
            item {
                SectionHeader(
                    title = "${state.currentSeason.emoji} ${state.currentSeason.displayName} Tarifleri",
                    subtitle = "Bu mevsime özel seçkiler"
                )
            }
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.seasonalCocktails) { cocktail ->
                        CocktailCard(
                            cocktail = cocktail,
                            onClick = { onCocktailClick(cocktail.id) },
                            onFavoriteClick = { viewModel.toggleFavorite(cocktail) },
                            modifier = Modifier.width(180.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        if (state.favorites.isNotEmpty()) {
            item {
                SectionHeader(
                    title = "❤️ Favorilerim",
                    subtitle = "Kaydettiğin kokteylller"
                )
            }
            items(state.favorites) { cocktail ->
                CocktailListItem(
                    cocktail = cocktail,
                    onClick = { onCocktailClick(cocktail.id) },
                    onFavoriteClick = { viewModel.toggleFavorite(cocktail) },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }
            item { Spacer(modifier = Modifier.height(8.dp)) }
        }

        item {
            SectionHeader(
                title = "🍹 Keşfet",
                subtitle = "Rastgele seçkiler"
            )
        }
        items(state.popularCocktails) { cocktail ->
            CocktailListItem(
                cocktail = cocktail,
                onClick = { onCocktailClick(cocktail.id) },
                onFavoriteClick = { viewModel.toggleFavorite(cocktail) },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
private fun SeasonBanner(state: HomeUiState, onSeeAll: () -> Unit) {
    val season = state.currentSeason
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        seasonColor(season.name).copy(alpha = 0.8f),
                        seasonColor(season.name).copy(alpha = 0.3f)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "Cocktail Assist",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
                Text(
                    text = "Ne içmek istersin?",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = season.emoji,
                        fontSize = 32.sp
                    )
                    Text(
                        text = "${season.displayName} kokteyülleri",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                Button(
                    onClick = onSeeAll,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Tümünü Gör")
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String, subtitle: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
