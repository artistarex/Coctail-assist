package com.cocktailassist.data.model

enum class Category(val displayName: String, val emoji: String) {
    ALL("Tümü", "🍹"),
    COCKTAIL("Kokteyl", "🍸"),
    SHOT("Shot", "🥃"),
    MOCKTAIL("Alkolsüz", "🧃"),
    TROPICAL("Tropikal", "🌴"),
    CLASSIC("Klasik", "🎩"),
    SOUR("Ekşi", "🍋"),
    SPARKLING("Köpüklü", "🥂"),
    HOT("Sıcak İçecek", "☕"),
    BEER("Bira Bazlı", "🍺"),
    WINE("Şarap Bazlı", "🍷");
}
