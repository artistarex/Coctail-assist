package com.cocktailassist.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cocktails")
data class Cocktail(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val category: String,
    val alcoholic: Boolean,
    val glass: String,
    val instructions: String,
    val imageEmoji: String,
    val ingredients: String,   // JSON list stored as string
    val measures: String,      // JSON list stored as string
    val season: String,        // "Spring", "Summer", "Fall", "Winter", "All"
    val tasteProfile: String,  // "Sweet", "Sour", "Bitter", "Spicy", "Refreshing"
    val difficulty: String,    // "Easy", "Medium", "Hard"
    val baseSpirit: String,    // "Vodka", "Gin", "Rum", "Tequila", "Whiskey", "Wine", "Beer", "None"
    val garnish: String,
    val description: String,
    val isFavorite: Boolean = false
)
