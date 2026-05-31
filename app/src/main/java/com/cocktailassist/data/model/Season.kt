package com.cocktailassist.data.model

enum class Season(val displayName: String, val emoji: String) {
    SPRING("Bahar", "🌸"),
    SUMMER("Yaz", "☀️"),
    FALL("Sonbahar", "🍂"),
    WINTER("Kış", "❄️"),
    ALL("Tüm Mevsimler", "🍹");

    companion object {
        fun current(): Season {
            val month = java.util.Calendar.getInstance().get(java.util.Calendar.MONTH) + 1
            return when (month) {
                3, 4, 5 -> SPRING
                6, 7, 8 -> SUMMER
                9, 10, 11 -> FALL
                else -> WINTER
            }
        }

        fun fromString(value: String): Season = entries.firstOrNull {
            it.name.equals(value, ignoreCase = true) || it.displayName.equals(value, ignoreCase = true)
        } ?: ALL
    }
}
