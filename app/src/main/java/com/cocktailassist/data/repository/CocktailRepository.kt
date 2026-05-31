package com.cocktailassist.data.repository

import com.cocktailassist.data.database.CocktailDao
import com.cocktailassist.data.model.Cocktail
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CocktailRepository @Inject constructor(private val dao: CocktailDao) {

    fun getAllCocktails(): Flow<List<Cocktail>> = dao.getAllCocktails()

    fun getCocktailById(id: Int): Flow<Cocktail?> = dao.getCocktailById(id)

    fun getCocktailsBySeason(season: String): Flow<List<Cocktail>> =
        dao.getCocktailsBySeason(season)

    fun getCocktailsByCategory(category: String): Flow<List<Cocktail>> =
        dao.getCocktailsByCategory(category)

    fun getFavorites(): Flow<List<Cocktail>> = dao.getFavorites()

    fun searchCocktails(query: String): Flow<List<Cocktail>> = dao.searchCocktails(query)

    fun getCocktailsByIngredients(ingredients: List<String>): Flow<List<Cocktail>> {
        val i1 = ingredients.getOrElse(0) { "" }
        val i2 = ingredients.getOrElse(1) { "" }
        val i3 = ingredients.getOrElse(2) { "" }
        return dao.getCocktailsByIngredients(i1, i2, i3)
    }

    fun filterCocktails(
        baseSpirit: String = "",
        alcoholic: Int = -1,
        difficulty: String = ""
    ): Flow<List<Cocktail>> = dao.filterCocktails(baseSpirit, alcoholic, difficulty)

    fun getAllBaseSpirits(): Flow<List<String>> = dao.getAllBaseSpirits()

    suspend fun toggleFavorite(cocktail: Cocktail) {
        dao.setFavorite(cocktail.id, !cocktail.isFavorite)
    }
}
