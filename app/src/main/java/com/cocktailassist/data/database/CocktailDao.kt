package com.cocktailassist.data.database

import androidx.room.*
import com.cocktailassist.data.model.Cocktail
import kotlinx.coroutines.flow.Flow

@Dao
interface CocktailDao {
    @Query("SELECT * FROM cocktails ORDER BY name ASC")
    fun getAllCocktails(): Flow<List<Cocktail>>

    @Query("SELECT * FROM cocktails WHERE id = :id")
    fun getCocktailById(id: Int): Flow<Cocktail?>

    @Query("SELECT * FROM cocktails WHERE season = :season OR season = 'All' ORDER BY name ASC")
    fun getCocktailsBySeason(season: String): Flow<List<Cocktail>>

    @Query("SELECT * FROM cocktails WHERE category = :category ORDER BY name ASC")
    fun getCocktailsByCategory(category: String): Flow<List<Cocktail>>

    @Query("SELECT * FROM cocktails WHERE isFavorite = 1 ORDER BY name ASC")
    fun getFavorites(): Flow<List<Cocktail>>

    @Query("""
        SELECT * FROM cocktails
        WHERE (:ingredient1 = '' OR ingredients LIKE '%' || :ingredient1 || '%')
        AND (:ingredient2 = '' OR ingredients LIKE '%' || :ingredient2 || '%')
        AND (:ingredient3 = '' OR ingredients LIKE '%' || :ingredient3 || '%')
        ORDER BY name ASC
    """)
    fun getCocktailsByIngredients(
        ingredient1: String,
        ingredient2: String,
        ingredient3: String
    ): Flow<List<Cocktail>>

    @Query("""
        SELECT * FROM cocktails
        WHERE name LIKE '%' || :query || '%'
           OR ingredients LIKE '%' || :query || '%'
           OR baseSpirit LIKE '%' || :query || '%'
           OR category LIKE '%' || :query || '%'
        ORDER BY name ASC
    """)
    fun searchCocktails(query: String): Flow<List<Cocktail>>

    @Query("""
        SELECT * FROM cocktails
        WHERE ingredients LIKE '%' || :ing || '%'
        ORDER BY
            (CASE WHEN season = :season THEN 0 ELSE 1 END),
            name ASC
    """)
    fun getCocktailsContainingIngredient(ing: String, season: String): Flow<List<Cocktail>>

    @Query("SELECT COUNT(*) FROM cocktails")
    suspend fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(cocktails: List<Cocktail>)

    @Update
    suspend fun update(cocktail: Cocktail)

    @Query("UPDATE cocktails SET isFavorite = :fav WHERE id = :id")
    suspend fun setFavorite(id: Int, fav: Boolean)

    @Query("SELECT DISTINCT baseSpirit FROM cocktails ORDER BY baseSpirit ASC")
    fun getAllBaseSpirits(): Flow<List<String>>

    @Query("""
        SELECT * FROM cocktails
        WHERE (:baseSpirit = '' OR baseSpirit = :baseSpirit)
        AND (:alcoholic = -1 OR alcoholic = :alcoholic)
        AND (:difficulty = '' OR difficulty = :difficulty)
        ORDER BY name ASC
    """)
    fun filterCocktails(
        baseSpirit: String,
        alcoholic: Int,
        difficulty: String
    ): Flow<List<Cocktail>>
}
