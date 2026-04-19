package com.example.myrecipes.ui.presentation.features.recipes.search.domain.usecase

import com.example.myrecipes.core.domain.model.RecipesResponseModel
import com.example.myrecipes.core.util.ResponseData
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.core.util.Task
import com.example.myrecipes.ui.presentation.features.recipes.search.domain.repository.SearchRecipesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface SearchRecipeUseCase {
    operator fun invoke(parameters: Parameters): Flow<ResponseData<List<RecipesResponseModel>>>
    data class Parameters(val query: String)
}

class SearchRecipeUseCaseImpl @Inject constructor(
    private val repository: SearchRecipesRepository
): SearchRecipeUseCase, Task<SearchRecipeUseCase.Parameters, List<RecipesResponseModel>>() {
    override suspend fun executeTask(parameters: SearchRecipeUseCase.Parameters): ResponseData<List<RecipesResponseModel>> {
        return try {
            when(val serviceResult = repository.search(parameters.query)) {
                is ServiceResult.Success -> {
                    if (serviceResult.data.isEmpty()) {
                        ResponseData.Empty
                    } else {
                        ResponseData.Success(serviceResult.data)
                    }
                }
                is ServiceResult.Error -> ResponseData.Error(Throwable(serviceResult.message))
            }
        } catch (e: Exception) {
            ResponseData.Error(e)
        }
    }

}