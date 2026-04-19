package com.example.myrecipes.ui.presentation.features.recipes.detail.di

import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.ui.presentation.features.recipes.detail.data.repository.RecipeDetailRepositoryImpl
import com.example.myrecipes.ui.presentation.features.recipes.detail.data.source.RecipeDetailRemoteDataSourceImpl
import com.example.myrecipes.ui.presentation.features.recipes.detail.domain.repository.RecipeDetailRepository
import com.example.myrecipes.ui.presentation.features.recipes.detail.domain.source.RecipeDetailRemoteDataSource
import com.example.myrecipes.ui.presentation.features.recipes.detail.domain.usecase.DeleteRecipeUseCase
import com.example.myrecipes.ui.presentation.features.recipes.detail.domain.usecase.DeleteRecipeUseCaseImpl
import com.example.myrecipes.ui.presentation.features.recipes.detail.domain.usecase.GetRecipeByIdUseCase
import com.example.myrecipes.ui.presentation.features.recipes.detail.domain.usecase.GetRecipeByIdUseCaseImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RecipeDetailModule {

    @Singleton
    @Provides
    fun provideRecipeDetailRemoteDataSource(
        recipesServiceApi: RecipesServiceApi
    ): RecipeDetailRemoteDataSource {
        return RecipeDetailRemoteDataSourceImpl(recipesServiceApi)
    }

    @Singleton
    @Provides
    fun provideRecipeDetailRepository(
        recipeDetailRemoteDataSource: RecipeDetailRemoteDataSource,
        dispatcherProvider: DispatcherProvider
    ): RecipeDetailRepository {
        return RecipeDetailRepositoryImpl(recipeDetailRemoteDataSource, dispatcherProvider)
    }

    @Singleton
    @Provides
    fun provideDeleteRecipeUseCase(
        recipeDetailRepository: RecipeDetailRepository
    ): DeleteRecipeUseCase {
        return DeleteRecipeUseCaseImpl(recipeDetailRepository)
    }

    @Singleton
    @Provides
    fun provideGetRecipeByIdUseCase(
        recipeDetailRepository: RecipeDetailRepository
    ): GetRecipeByIdUseCase {
        return GetRecipeByIdUseCaseImpl(recipeDetailRepository)
    }
}