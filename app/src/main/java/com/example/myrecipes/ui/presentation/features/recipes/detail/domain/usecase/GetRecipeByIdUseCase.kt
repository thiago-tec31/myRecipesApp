package com.example.myrecipes.ui.presentation.features.recipes.detail.domain.usecase

import com.example.myrecipes.core.domain.model.RecipeDetailModel
import com.example.myrecipes.core.util.ResponseData
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.core.util.Task
import com.example.myrecipes.ui.presentation.features.recipes.detail.domain.repository.RecipeDetailRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface GetRecipeByIdUseCase {
    operator fun invoke(parameters: Parameters): Flow<ResponseData<RecipeDetailModel>>
    data class Parameters(val recipeId: String)

}

class GetRecipeByIdUseCaseImpl @Inject constructor(
    private val recipeDetailRepository: RecipeDetailRepository
): GetRecipeByIdUseCase, Task<GetRecipeByIdUseCase.Parameters, RecipeDetailModel>() {

    override suspend fun executeTask(parameters: GetRecipeByIdUseCase.Parameters): ResponseData<RecipeDetailModel> {
        return try {
            when(val result = recipeDetailRepository.getRecipeById(parameters.recipeId)) {
                is ServiceResult.Success -> ResponseData.Success(result.data)
                is ServiceResult.Error -> ResponseData.Error(Throwable(result.message))
            }
        } catch (e: Exception) {
            ResponseData.Error(e)
        }
    }
}