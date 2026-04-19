package com.example.myrecipes.ui.presentation.features.recipes.search.data.repository

import com.example.myrecipes.core.domain.model.RecipesResponseModel
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.ui.presentation.features.recipes.search.domain.repository.SearchRecipesRepository
import com.example.myrecipes.ui.presentation.features.recipes.search.domain.source.SearchRecipesRemoteDataSource
import kotlinx.coroutines.withContext
import javax.inject.Inject

class SearchRecipesRepositoryImpl @Inject constructor(
    private val remoteDataSource: SearchRecipesRemoteDataSource,
    private val dispatcherProvider: DispatcherProvider
): SearchRecipesRepository  {
    override suspend fun search(nameOrIngredient: String): ServiceResult<List<RecipesResponseModel>> {
        return withContext(dispatcherProvider.io()) {
            remoteDataSource.search(nameOrIngredient)
        }
    }
}