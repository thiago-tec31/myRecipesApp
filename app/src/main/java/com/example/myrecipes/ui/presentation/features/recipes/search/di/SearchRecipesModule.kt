package com.example.myrecipes.ui.presentation.features.recipes.search.di

import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.ui.presentation.features.recipes.search.data.repository.SearchRecipesRepositoryImpl
import com.example.myrecipes.ui.presentation.features.recipes.search.data.source.SearchRecipesRemoteDataSourceImpl
import com.example.myrecipes.ui.presentation.features.recipes.search.domain.repository.SearchRecipesRepository
import com.example.myrecipes.ui.presentation.features.recipes.search.domain.source.SearchRecipesRemoteDataSource
import com.example.myrecipes.ui.presentation.features.recipes.search.domain.usecase.SearchRecipeUseCase
import com.example.myrecipes.ui.presentation.features.recipes.search.domain.usecase.SearchRecipeUseCaseImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SearchRecipesModule {

    @Provides
    @Singleton
    fun provideSearchRecipesRemoteDataSource(
        serviceApi: RecipesServiceApi
    ): SearchRecipesRemoteDataSource {
        return SearchRecipesRemoteDataSourceImpl(serviceApi)
    }

    @Provides
    @Singleton
    fun provideSearchRecipesRepository(
        remoteDataSource: SearchRecipesRemoteDataSource,
        dispatcherProvider: DispatcherProvider
    ): SearchRecipesRepository {
        return SearchRecipesRepositoryImpl(remoteDataSource, dispatcherProvider)
    }

    @Provides
    @Singleton
    fun provideSearchRecipesUseCase(
        recipesRepository: SearchRecipesRepository
    ): SearchRecipeUseCase {
        return SearchRecipeUseCaseImpl(recipesRepository)
    }
}