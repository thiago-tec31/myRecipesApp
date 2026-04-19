package com.example.myrecipes.ui.presentation.features.recipes.list.data.repository

import com.example.myrecipes.core.domain.model.RecipesResponseModel
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.recipes.list.domain.repository.GetRecipesByUserRepository
import com.example.myrecipes.ui.presentation.features.recipes.list.domain.source.GetRecipesByUserRemoteDataSource
import kotlinx.coroutines.withContext
import javax.inject.Inject

class GetRecipesByUserRepositoryImpl @Inject constructor(
    private val remoteDataSource: GetRecipesByUserRemoteDataSource,
    private val dispatcherProvider: DispatcherProvider
): GetRecipesByUserRepository {
    override suspend fun getRecipesByUser(category: Int?): ServiceResult<List<RecipesResponseModel>> {
        return withContext(dispatcherProvider.io()) {
            remoteDataSource.getRecipesByUser(category)
        }
    }
}