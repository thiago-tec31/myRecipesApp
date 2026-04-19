package com.example.myrecipes.ui.presentation.features.recipes.detail.domain.usecase

import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.util.ResponseData
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.core.util.Task
import com.example.myrecipes.ui.presentation.features.recipes.detail.domain.repository.RecipeDetailRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface DeleteRecipeUseCase {
    operator fun invoke(parameters: Parameters): Flow<ResponseData<SimpleResponseModel>>
    data class Parameters(val recipeId: String)

}

class DeleteRecipeUseCaseImpl @Inject constructor(
    private val recipeDetailRepository: RecipeDetailRepository
): DeleteRecipeUseCase, Task<DeleteRecipeUseCase.Parameters, SimpleResponseModel>() {
    override suspend fun executeTask(parameters: DeleteRecipeUseCase.Parameters): ResponseData<SimpleResponseModel> {
        return try {
            when(val result = recipeDetailRepository.deleteRecipe(parameters.recipeId)) {
                is ServiceResult.Success -> ResponseData.Success(result.data)
                is ServiceResult.Error -> ResponseData.Error(Throwable(result.message))
            }
        } catch (e: Exception) {
            ResponseData.Error(e)
        }
    }
}