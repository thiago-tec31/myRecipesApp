package com.example.myrecipes.ui.presentation.features.recipes.list.di

import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.ui.presentation.features.recipes.list.data.repository.GetRecipesByUserRepositoryImpl
import com.example.myrecipes.ui.presentation.features.recipes.list.data.source.GetRecipesByUserRemoteDataSourceImpl
import com.example.myrecipes.ui.presentation.features.recipes.list.domain.repository.GetRecipesByUserRepository
import com.example.myrecipes.ui.presentation.features.recipes.list.domain.source.GetRecipesByUserRemoteDataSource
import com.example.myrecipes.ui.presentation.features.recipes.list.domain.usecase.GetRecipesByUserUseCase
import com.example.myrecipes.ui.presentation.features.recipes.list.domain.usecase.GetRecipesByUserUseCaseImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ListRecipesModule {

    @Provides
    @Singleton
    fun provideGetRecipesByUserRemoteDataSource(
        recipesServiceApi: RecipesServiceApi
    ): GetRecipesByUserRemoteDataSource {
        return GetRecipesByUserRemoteDataSourceImpl(recipesServiceApi)
    }

    @Provides
    @Singleton
    fun provideGetRecipesByUserRepository(
        remoteDataSource: GetRecipesByUserRemoteDataSource,
        dispatcherProvider: DispatcherProvider
    ): GetRecipesByUserRepository {
        return GetRecipesByUserRepositoryImpl(remoteDataSource, dispatcherProvider)
    }

    @Provides
    @Singleton
    fun provideGetRecipesByUserUseCase(
        getRecipesByUserRepository: GetRecipesByUserRepository
    ): GetRecipesByUserUseCase {
        return GetRecipesByUserUseCaseImpl(getRecipesByUserRepository)
    }
}