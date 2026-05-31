package com.cocktailassist.di

import android.content.Context
import com.cocktailassist.data.database.CocktailDao
import com.cocktailassist.data.database.CocktailDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): CocktailDatabase =
        CocktailDatabase.getDatabase(context)

    @Provides
    @Singleton
    fun provideCocktailDao(db: CocktailDatabase): CocktailDao = db.cocktailDao()
}
