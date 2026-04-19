package com.example.myrecipes.ui.presentation.features.recipes.add_update.di

import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.ui.presentation.features.recipes.add_update.data.repository.AddUpdateRecipeRepositoryImpl
import com.example.myrecipes.ui.presentation.features.recipes.add_update.data.source.AddUpdateRecipeRemoteDataSourceImpl
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.repository.AddUpdateRecipeRepository
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.source.AddUpdateRecipeRemoteDataSource
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.usecase.AddRecipeUseCase
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.usecase.AddRecipeUseCaseImpl
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.usecase.UpdateRecipeUseCase
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.usecase.UpdateRecipeUseCaseImpl
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.usecase.ValidateAddUpdateRecipeInputUseCase
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.usecase.ValidateAddUpdateRecipeInputUseCaseImpl
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.usecase.ValidateDialogInputUseCase
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.usecase.ValidateDialogInputUseCaseImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AddUpdateRecipeModule {

    @Provides
    @Singleton
    fun provideAddUpdateRecipeRemoteDataSource(
        recipesServiceApi: RecipesServiceApi
    ): AddUpdateRecipeRemoteDataSource {
        return AddUpdateRecipeRemoteDataSourceImpl(serviceApi = recipesServiceApi)
    }

    @Provides
    @Singleton
    fun provideAddUpdateRecipeRepository(
        addUpdateRecipeRemoteDataSource: AddUpdateRecipeRemoteDataSource,
        dispatcherProvider: DispatcherProvider
    ): AddUpdateRecipeRepository {
        return AddUpdateRecipeRepositoryImpl(addUpdateRecipeRemoteDataSource, dispatcherProvider)
    }

    @Provides
    @Singleton
    fun provideAddRecipeUseCase(
        addUpdateRecipeRepository: AddUpdateRecipeRepository
    ): AddRecipeUseCase {
        return AddRecipeUseCaseImpl(addUpdateRecipeRepository)
    }

    @Provides
    @Singleton
    fun provideUpdateRecipeUseCase(
        addUpdateRecipeRepository: AddUpdateRecipeRepository
    ): UpdateRecipeUseCase {
        return UpdateRecipeUseCaseImpl(addUpdateRecipeRepository)
    }

    @Provides
    @Singleton
    fun provideValidateAddUpdateRecipeInputUseCase(): ValidateAddUpdateRecipeInputUseCase {
        return ValidateAddUpdateRecipeInputUseCaseImpl()
    }

    @Provides
    @Singleton
    fun provideDialogValidateAddUpdateRecipeInputUseCase(): ValidateDialogInputUseCase {
        return ValidateDialogInputUseCaseImpl()
    }
}
