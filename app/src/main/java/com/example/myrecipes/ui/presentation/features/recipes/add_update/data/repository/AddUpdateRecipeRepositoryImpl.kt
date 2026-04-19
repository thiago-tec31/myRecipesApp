package com.example.myrecipes.ui.presentation.features.recipes.add_update.data.repository

import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.model.AddUpdateRecipeRequestModel
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.repository.AddUpdateRecipeRepository
import com.example.myrecipes.ui.presentation.features.recipes.add_update.domain.source.AddUpdateRecipeRemoteDataSource
import kotlinx.coroutines.withContext
import javax.inject.Inject

class AddUpdateRecipeRepositoryImpl @Inject constructor(
    private val remoteDataSource: AddUpdateRecipeRemoteDataSource,
    private val dispatcherProvider: DispatcherProvider
) : AddUpdateRecipeRepository {
    override suspend fun addRecipe(addUpdateRecipeRequest: AddUpdateRecipeRequestModel): ServiceResult<SimpleResponseModel> {
        return withContext(dispatcherProvider.io()) {
            remoteDataSource.addRecipe(addUpdateRecipeRequest)
        }
    }

    override suspend fun updateRecipe(
        recipeId: String,
        addUpdateRecipeRequest: AddUpdateRecipeRequestModel
    ): ServiceResult<SimpleResponseModel> {
        return withContext(dispatcherProvider.io()) {
            remoteDataSource.updateRecipe(recipeId, addUpdateRecipeRequest)
        }
    }
}