package com.cocktailassist.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cocktailassist.data.model.Cocktail
import com.cocktailassist.ui.theme.*

@Composable
fun CocktailCard(
    cocktail: Cocktail,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box {
            Column(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    categoryColor(cocktail.category).copy(alpha = 0.7f),
                                    categoryColor(cocktail.category).copy(alpha = 0.3f)
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = cocktail.imageEmoji,
                        fontSize = 52.sp
                    )
                }

                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = cocktail.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = cocktail.description,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CategoryChip(
                            text = cocktail.category,
                            color = categoryColor(cocktail.category)
                        )
                        CategoryChip(
                            text = cocktail.difficulty,
                            color = difficultyColor(cocktail.difficulty)
                        )
                        if (!cocktail.alcoholic) {
                            CategoryChip(text = "Alkolsüz", color = MocktailColor)
                        }
                    }
                }
            }

            IconButton(
                onClick = onFavoriteClick,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(4.dp)
            ) {
                Icon(
                    imageVector = if (cocktail.isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = null,
                    tint = if (cocktail.isFavorite) Color.Red else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun CocktailListItem(
    cocktail: Cocktail,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(categoryColor(cocktail.category).copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = cocktail.imageEmoji, fontSize = 28.sp)
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = cocktail.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${cocktail.baseSpirit} • ${cocktail.glass}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    CategoryChip(
                        text = cocktail.category,
                        color = categoryColor(cocktail.category)
                    )
                    CategoryChip(
                        text = seasonEmoji(cocktail.season),
                        color = seasonColor(cocktail.season)
                    )
                }
            }

            IconButton(onClick = onFavoriteClick) {
                Icon(
                    imageVector = if (cocktail.isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = null,
                    tint = if (cocktail.isFavorite) Color.Red else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun CategoryChip(text: String, color: Color) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(color.copy(alpha = 0.15f))
            .padding(horizontal = 8.dp, vertical = 2.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = FontWeight.Medium
        )
    }
}

fun categoryColor(category: String): Color = when (category) {
    "Cocktail" -> CocktailColor
    "Shot" -> ShotColor
    "Mocktail" -> MocktailColor
    "Tropical" -> TropicalColor
    "Classic" -> ClassicColor
    "Hot" -> HotColor
    "Sparkling" -> SparklingColor
    "Sour" -> Color(0xFFCDDC39)
    else -> CocktailColor
}

fun difficultyColor(difficulty: String): Color = when (difficulty) {
    "Easy" -> Color(0xFF66BB6A)
    "Medium" -> Color(0xFFFFA726)
    "Hard" -> Color(0xFFEF5350)
    else -> Color(0xFF66BB6A)
}

fun seasonColor(season: String): Color = when (season) {
    "Spring" -> SpringColor
    "Summer" -> SummerColor
    "Fall" -> FallColor
    "Winter" -> WinterColor
    else -> Color(0xFF9E9E9E)
}

fun seasonEmoji(season: String): String = when (season) {
    "Spring" -> "🌸 Bahar"
    "Summer" -> "☀️ Yaz"
    "Fall" -> "🍂 Sonbahar"
    "Winter" -> "❄️ Kış"
    else -> "🍹 Her Mevsim"
}
